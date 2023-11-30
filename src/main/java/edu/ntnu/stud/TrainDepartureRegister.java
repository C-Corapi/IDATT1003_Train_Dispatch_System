package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class TrainDepartureRegister {
  
  private final HashMap<Integer, TrainDeparture> trainDepartures;
  private LocalTime time;
  
  public TrainDepartureRegister(LocalTime time) {
    setTime(time);
    this.trainDepartures = new HashMap<>();
  }
  
  public HashMap<Integer, TrainDeparture> getTrainDepartures() {
    return trainDepartures;
  }
  
  public void setTime(LocalTime time) {
    this.time = time;
  }
  
  public LocalTime getTime() {
    return time;
  }
  
  public void addTrainDeparture(int trainNumber, String destination, TrainLine line, int track,
                                LocalTime departureTime, int delay)
      throws IllegalArgumentException {
    if (AvailabilityManager.checkForTakenTrainNumber(trainNumber)) {
      throw new IllegalArgumentException("Train number" + trainNumber + " already exists");
    }
    TrainDeparture trainDeparture = new TrainDeparture(trainNumber, destination, line, track,
        departureTime, delay);
    
    trainDepartures.put(trainDeparture.getTrainNumber(), trainDeparture);
  }
  
  public TrainDeparture getTrainDepartureFromNumber(int trainNumber)
      throws IllegalArgumentException {
    if (!trainDepartures.containsKey(trainNumber)) {
      throw new IllegalArgumentException("Train number " + trainNumber + " does not exist");
    }
    return trainDepartures.get(trainNumber);
  }
  
  public List<TrainDeparture> getTrainDepartureFromDestination(String destination)
      throws IllegalArgumentException {
    if (destination.isEmpty()) {
      throw new IllegalArgumentException("Destination cannot be empty");
    } else if (!AvailabilityManager.checkIfDestinationExists(destination)) {
      throw new IllegalArgumentException("Train with destination " + destination + " does not exist");
    }
    return getTrainDepartures().values().stream()
        .filter(trainDeparture -> trainDeparture.getDestination().equalsIgnoreCase(destination))
        .collect(Collectors.toList());
  }
  
  public void removeDepartedTrains() {
    getTrainDepartures().values().removeIf(trainDeparture -> trainDeparture.getDepartureTime()
        .isAfter(getTime()));
  }
  
  public void updateDelay(int delay, int trainNumber) {
    if (!getTrainDepartures().containsKey(trainNumber)) {
      throw new IllegalArgumentException("Train with number " + trainNumber+ " does not exist");
    }
    getTrainDepartures().get(trainNumber).setDelay(delay);
  }
  
  public void updateTrack(int track, int trainNumber) {
    if (!getTrainDepartures().containsKey(trainNumber)) {
      throw new IllegalArgumentException("Train with number " + trainNumber+ " does not exist");
    }
    getTrainDepartures().get(trainNumber).setTrack(track);
  }
}
