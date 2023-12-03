package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class TrainDepartureRegister {
  
  private final HashMap<Integer, TrainDeparture> trainDepartures;
  private LocalTime time;
  
  private final ValidityManager validityManager;
  
  public TrainDepartureRegister(LocalTime time, ValidityManager validityManager) {
    this.validityManager = validityManager;
    this.trainDepartures = new HashMap<>();
    this.time = time;
  }
  
  public HashMap<Integer, TrainDeparture> getTrainDepartures() {
    return trainDepartures;
  }
  
  public void setTime(LocalTime time) {
    this.time = time;
    removeDepartedTrains();
  }
  
  public LocalTime getTime() {
    return time;
  }
  
  public void addTrainDeparture(int trainNumber, String destination, TrainLines line, int track,
                                LocalTime departureTime, int delay) {
    
    TrainDeparture trainDeparture = new TrainDeparture(trainNumber, destination, line, track,
        departureTime, delay, validityManager);
    
    trainDepartures.put(trainDeparture.getTrainNumber(), trainDeparture);
  }
  
  public TrainDeparture getTrainDepartureFromNumber(int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "old");
    
    return trainDepartures.get(trainNumber);
  }
  
  public List<TrainDeparture> getTrainDepartureFromDestination(String destination) {
    validityManager.validateDestinationParameter(destination, "old");
   
    return getTrainDepartures().values().stream()
        .filter(trainDeparture -> trainDeparture.getDestination().equalsIgnoreCase(destination))
        .collect(Collectors.toList());
  }
  
  public void removeDepartedTrains() {
    getTrainDepartures().values().removeIf(trainDeparture -> trainDeparture.getDepartureTime()
        .isAfter(getTime()));
  }
  
  public void updateDelay(int delay, int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "old");
    
    getTrainDepartures().get(trainNumber).setDelay(delay);
  }
  
  public void updateTrack(int track, int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "old");
    validityManager.validateTrackParameter(track, getTrainDepartures().get(trainNumber)
            .getDepartureTime(), getTrainDepartures().get(trainNumber).getDelayedDepartureTime());
    getTrainDepartures().get(trainNumber).setTrack(track);
  }
  
  public void removeTrack(int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "old");
    
    getTrainDepartures().get(trainNumber).removeTrack();
  }
  
  public HashMap<Integer, TrainDeparture> getTrainDeparturesSortedByDepartureTime() {
    return getTrainDepartures().values().stream()
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime))
        .collect(Collectors.toMap(TrainDeparture::getTrainNumber, trainDeparture -> trainDeparture,
            (trainDeparture1, trainDeparture2) -> trainDeparture1, HashMap::new));
  }
  
  public String toString() {
    String header = String.format("%-20s%-20s%-20s%-20s%-20s%-20s%-20s",
        "| Train | ", " | Destination | ", " | Line | ",
        " | Track | ", " | Departure | ", "Delay | ", " | Updated Departure Time | ");
    
    return header + "\n" + getTrainDeparturesSortedByDepartureTime().values()
        .stream()
        .map(TrainDeparture::toSingleLineString)
        .collect(Collectors.joining("\n"));
  }
}
