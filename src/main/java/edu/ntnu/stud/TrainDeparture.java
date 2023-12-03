package edu.ntnu.stud;

import java.time.LocalTime;

public class TrainDeparture {
  
  private static final int UNASSIGNED_TRACK_NUMBER = -1;
  private static final int NO_DELAY = 0;
  private static final int ZERO = 0;
  
  private final int trainNumber;
  private final String destination;
  private final TrainLines line;
  private final LocalTime departureTime;
  private int track;
  private LocalTime updatedDepartureTime;
  private int delay;
  
  ValidityManager validityManager;
  
  public TrainDeparture(int trainNumber, String destination, TrainLines line, int track,
                        LocalTime departureTime, int delay, ValidityManager validityManager) {
    
    this. validityManager = validityManager;
    validityManager.validateTrainNumberParameter(trainNumber, "new");
    validityManager.validateDestinationParameter(destination, "new");
    validityManager.validateLineParameter(line);
    validityManager.validateDepartureTimeParameter(departureTime);
    setTrack(track);
    setDelay(delay);
    
    this.trainNumber = trainNumber;
    validityManager.addTrainNumber(trainNumber);
    
    this.destination = destination;
    validityManager.addDestination(destination);
    
    this.line = line;
    this.departureTime = departureTime;
    this.updatedDepartureTime = getDepartureTime();
  }
  
  public void setDelay(int delay) throws IllegalArgumentException {
    validityManager.validateDelayParameter(delay, getDelayedDepartureTime());
    this.delay += delay;
    delayDepartureTime(delay);
  }
  
  private void delayDepartureTime(int delay) {
    this.updatedDepartureTime = getDelayedDepartureTime().plusMinutes(delay);
  }
  
  public void setTrack(int track) throws IllegalArgumentException {
    LocalTime occupiedTrackLowerLimit = departureTime.minusMinutes(4);
    LocalTime occupiedTrackUpperLimit = updatedDepartureTime.plusMinutes(3);
    
    validityManager.validateTrackParameter(track, occupiedTrackLowerLimit, occupiedTrackUpperLimit);
    
    if (track == ZERO) {
      this.track = UNASSIGNED_TRACK_NUMBER;
    } else {
      this.track = track;
      
      validityManager.addOccupiedTrack(getDepartureTime(), track);
    }
  }
  
  public void removeTrack() {
    validityManager.removeOccupiedTrack(getDepartureTime(), getTrack());
    this.track = UNASSIGNED_TRACK_NUMBER;
  }
  
  public int getTrainNumber() {
    return trainNumber;
  }
  
  public String getDestination() {
    return destination;
  }
  
  public TrainLines getLine() {
    return line;
  }
  
  public int getTrack() {
    return track;
  }
  
  public LocalTime getDepartureTime() {
    return departureTime;
  }
  
  public LocalTime getDelayedDepartureTime() {
    return updatedDepartureTime;
  }
  
  public int getDelay() {
    return delay;
  }
  
  public String toString() {
    if (delay == NO_DELAY) {
      return String.format("Train number: %d%nDestination: %s%nLine: %s%nTrack: %d%nDeparture"
          + " Time: %s%nDelay: 0", getTrainNumber(), getDestination(), getLine(),
          getTrack(), getDepartureTime());
    }
    return String.format("Train number: %d%nDestination: %s%nLine: %s%nTrack: %d%nDeparture Time: "
            + "%s%nDelay: %d%nDelayed Departure Time: %s%n",
        getTrainNumber(), getDestination(), getLine(), getTrack(), getDepartureTime(), getDelay(),
        getDelayedDepartureTime());
  }
  
  public String toSingleLineString() {
    if (delay == NO_DELAY) {
      return String.format("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | ",
          getTrainNumber(), getDestination(), getLine(), getTrack(), getDepartureTime(),
          getDelay());
    }
    return String.format("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | %-20s | ",
        getTrainNumber(), getDestination(), getLine(), getTrack(),
        getDepartureTime(), getDelay(), getDelayedDepartureTime());
  }
}