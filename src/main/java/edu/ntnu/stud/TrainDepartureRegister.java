package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class TrainDepartureRegister {
  
  private HashMap<Integer, TrainDeparture> trainDepartures;
  private LocalTime time;
  
  private final ValidityManager validityManager;
  
  public TrainDepartureRegister(LocalTime time, ValidityManager validityManager) {
    validityManager.validateTimeParameter(time);
    this.validityManager = validityManager;
    this.trainDepartures = new HashMap<>();
    this.time = time;
  }
  
  public void sortTrainDeparturesByDepartureTime() {
    trainDepartures = trainDepartures.values().stream()
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime))
        .collect(Collectors.toMap(TrainDeparture::getTrainNumber, trainDeparture -> trainDeparture,
            (trainDeparture1, trainDeparture2) -> trainDeparture1, LinkedHashMap::new));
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
                                LocalTime departureTime, LocalTime delay) {
    
    TrainDeparture trainDeparture = new TrainDeparture(trainNumber, destination, line, track,
        departureTime, delay, validityManager);
    
    trainDepartures.put(trainDeparture.getTrainNumber(), trainDeparture);
    sortTrainDeparturesByDepartureTime();
  }
  
  public TrainDeparture getTrainDepartureFromNumber(int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "later");
    
    return trainDepartures.get(trainNumber);
  }
  
  public String getTrainDepartureFromDestination(String destination) {
    validityManager.validateDestinationParameter(destination, "later");
    
    HashMap<Integer, TrainDeparture> trainsSortedByDestination
        = getTrainDepartures().values().stream()
        .filter(trainDeparture -> trainDeparture.getDestination().equalsIgnoreCase(destination))
        .collect(Collectors.toMap(TrainDeparture::getTrainNumber, trainDeparture -> trainDeparture,
            (trainDeparture1, trainDeparture2) -> trainDeparture1, HashMap::new));
    
    String header = String.format("| %-12s | %-18s | %-10s | %-24s | %-20s | %-10s | %-22s |",
        "Train", "Destination", "Line",
        "Track", "Departure Time", "Delay", "Delayed Departure Time");
    
    return header + "\n" + trainsSortedByDestination.values()
        .stream()
        .map(TrainDeparture::toSingleLineString)
        .collect(Collectors.joining("\n"));
  }
  
  public void removeDepartedTrains() {
    getTrainDepartures().values().removeIf(trainDeparture -> trainDeparture.getDepartureTime()
        .isBefore(getTime()));
  }
  
  public void updateDelay(LocalTime delay, int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "later");
    validityManager.validateDelayParameter(delay, getTrainDepartures().get(trainNumber).getDelayedDepartureTime());
    getTrainDepartures().get(trainNumber).setDelay(delay, "later");
  }
  
  public void updateTrack(int track, int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "later");
    validityManager.validateTrackParameter(track, getTrainDepartures().get(trainNumber)
            .getDepartureTime(), getTrainDepartures().get(trainNumber).getDelayedDepartureTime());
    getTrainDepartures().get(trainNumber).setTrack(track);
  }
  
  public void removeTrack(int trainNumber) {
    validityManager.validateTrainNumberParameter(trainNumber, "later");
    
    getTrainDepartures().get(trainNumber).removeTrack();
  }
  
  public String toString() {
    sortTrainDeparturesByDepartureTime();
    String header = String.format("| %-12s | %-18s | %-10s | %-24s | %-20s | %-10s | %-22s |",
        "Train", "Destination", "Line",
        "Track (-1 if unassigned)", "Departure Time", "Delay", "Delayed Departure Time")
        + "\n-----------------------------------------------------------------------"
        + "-------------------------------------------------------------------";
    
    return header + "\n" + getTrainDepartures().values()
        .stream()
        .map(TrainDeparture::toSingleLineString)
        .collect(Collectors.joining("\n"));
  }
}