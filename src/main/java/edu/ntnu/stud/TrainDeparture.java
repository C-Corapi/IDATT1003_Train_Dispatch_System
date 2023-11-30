package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.EnumSet;
import java.util.Set;

public class TrainDeparture {

  private static final int MAX_HOURS = 23;
  private static final int MAX_MINUTES = 59;
  private static final int ZERO = 0;
  private static final int UNASSIGNED_TRACK_NUMBER = -1;
  
  private final int trainNumber;
  private final String destination;
  private final TrainLine line;
  private final LocalTime departureTime;
  private int track;
  private LocalTime updatedDepartureTime;
  private int delay;
  
  public TrainDeparture(int trainNumber, String destination, TrainLine line, int track,
                        LocalTime departureTime, int delay) {
    validateTrainNumber(trainNumber);
    validateDestination(destination);
    validateLine(line);
    validateDepartureTime(departureTime);
    setTrack(track);
    setDelay(delay);
    
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.line = line;
    this.departureTime = departureTime;
    this.updatedDepartureTime = getDepartureTime();
  }
  
  private void validateTrainNumber(int trainNumber) throws IllegalArgumentException {
    if (trainNumber <= ZERO) {
      throw new IllegalArgumentException("Train number cannot be less than or equal to 0");
    } else if (AvailabilityManager.checkForTakenTrainNumber(trainNumber)) {
      throw new IllegalArgumentException("Train with number " + trainNumber + " already exists");
    }
    AvailabilityManager.addTrainNumber(trainNumber);
  }
  
  private void validateDestination(String destination) {
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination cannot be null or blank");
    }
    AvailabilityManager.addDestination(destination);
  }
  
  private void validateLine(TrainLine line) throws IllegalArgumentException {
    if (line == null) {
      throw new IllegalArgumentException("Line cannot be null");
    }
    Set<TrainLine> validLines = EnumSet.allOf(TrainLine.class);
    if (!validLines.contains(line)) {
      throw new IllegalArgumentException("Line " + line + " is not a valid line or "
          + "does not run through this train station");
    }
  }
  
  private void validateDepartureTime(LocalTime departureTime) throws IllegalArgumentException {
    if (departureTime.isBefore(LocalTime.of(ZERO, ZERO)) || departureTime.isAfter(LocalTime
        .of(MAX_HOURS, MAX_MINUTES))) {
      throw new IllegalArgumentException("Departure time must be between 00:00 and 23:59");
    }
  }
  
  private void updateDepartureTime(int delay) {
    this.updatedDepartureTime = getUpdatedDepartureTime().plusMinutes(delay);
  }
  
  public int getTrainNumber() {
    return trainNumber;
  }
  
  public String getDestination() {
    return destination;
  }
  
  public TrainLine getLine() {
    return line;
  }
  
  public int getTrack() {
    return track;
  }
  
  public void setTrack(int track) throws IllegalArgumentException {
    LocalTime occupiedTrackLowerLimit = departureTime.minusMinutes(4);
    LocalTime occupiedTrackUpperLimit = updatedDepartureTime.plusMinutes(3);
    
    if (track < ZERO) {
      throw new IllegalArgumentException("Invalid track number: " + track);
    } else if (AvailabilityManager.checkForOccupiedTrack(track, occupiedTrackLowerLimit,
        occupiedTrackUpperLimit)) {
      throw new IllegalArgumentException("Track " + track + " is already occupied");
    } else if (track == ZERO) {
      this.track = UNASSIGNED_TRACK_NUMBER;
    } else {
      this.track = track;
      AvailabilityManager.addOccupiedTrack(getDepartureTime(), track);
    }
  }
  
  public LocalTime getDepartureTime() {
    return departureTime;
  }
  
  public LocalTime getUpdatedDepartureTime() {
    return updatedDepartureTime;
  }
  
  public int getDelay() {
    return delay;
  }
  
  public void setDelay(int delay) throws IllegalArgumentException {
    if (delay < ZERO) {
      throw new IllegalArgumentException("The delay must be greater than or equal to 0");
    } else if (getUpdatedDepartureTime().plusMinutes(delay).isAfter(LocalTime
        .of(MAX_HOURS, MAX_MINUTES))) {
      throw new IllegalArgumentException("The delay" + delay
          + " cannot make departure time exceed 23:59");
    }
    this.delay += delay;
    updateDepartureTime(delay);
  }
  
  public String toString() {
    return "Train number: " + getTrainNumber()
        + "\nDestination: " + getDestination() + ", "
        + "\nLine: " + getLine() + ", "
        + "\nTrack: " + getTrack() + ", "
        + "\nDeparture time: " + getDepartureTime() + ", "
        + "\nDelay: " + getDelay();
  }
}