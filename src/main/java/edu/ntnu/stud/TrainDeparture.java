package edu.ntnu.stud;

import java.time.Duration;
import java.time.LocalTime;

public class TrainDeparture {
  
  private static final int UNASSIGNED_TRACK_NUMBER = -1;
  private static final LocalTime NO_DELAY = LocalTime.of(0, 0);
  private static final int ZERO = 0;
  
  private final int trainNumber;
  private final String destination;
  private final TrainLines line;
  private final LocalTime departureTime;
  private int track;
  private LocalTime delayedDepartureTime;
  private LocalTime delay;
  
  ValidityManager validityManager;
  
  public TrainDeparture(int trainNumber, String destination, TrainLines line, int track,
                        LocalTime departureTime, LocalTime delay, ValidityManager validityManager) {
    
    validityManager.validateTrainNumberParameter(trainNumber, "initial");
    validityManager.validateDestinationParameter(destination, "initial");
    validityManager.validateLineParameter(line);
    validityManager.validateDepartureTimeParameter(departureTime);
    
    this. validityManager = validityManager;
    
    this.trainNumber = trainNumber;
    validityManager.addTrainNumber(trainNumber);
    
    this.destination = destination;
    validityManager.addDestination(destination);
    
    this.line = line;
    this.departureTime = departureTime;
    
    setDelayedDepartureTime(delay, "initial");
    setDelay(delay, "initial");
    setTrack(track);
  }
  
  public void setDelay(LocalTime delay, String context) {
    if (context.equalsIgnoreCase("initial")) {
      validityManager.validateDelayParameter(delay, getDepartureTime());
      if (delay.equals(NO_DELAY)) {
        this.delay = NO_DELAY;
      } else {
        this.delay = delay;
        setDelayedDepartureTime(delay, "initial");
      }
    } else if (context.equalsIgnoreCase("later")) {
      validityManager.validateDelayParameter(delay, getDelayedDepartureTime());
      if (delay.equals(NO_DELAY)) {
        this.delay = NO_DELAY;
        setDelayedDepartureTime(delay, "later");
      } else {
        this.delay = getDelay().plus(Duration.ofMinutes(delay.getMinute())
            .plusHours(delay.getHour()));
        setDelayedDepartureTime(delay, "later");
      }
    }
  }
  
  public void setDelayedDepartureTime(LocalTime delay, String context) {
    if (context.equalsIgnoreCase("initial")) {
      validityManager.validateDelayParameter(delay, getDepartureTime());
      if (delay.equals(NO_DELAY)) {
        this.delayedDepartureTime = getDepartureTime();
      } else {
        this.delayedDepartureTime = getDepartureTime().plus(Duration.ofMinutes(delay.getMinute())
            .plusHours(delay.getHour()));
      }
    } else if (context.equalsIgnoreCase("later")) {
      validityManager.validateDelayParameter(delay, getDelayedDepartureTime());
      if (delay.equals(NO_DELAY)) {
        this.delayedDepartureTime = getDepartureTime();
      } else {
        this.delayedDepartureTime = getDelayedDepartureTime().plus(Duration
            .ofMinutes(delay.getMinute()).plusHours(delay.getHour()));
      }
    }
  }
  
  public void setTrack(int track) {
    LocalTime occupiedTrackLowerLimit = getDepartureTime().minusMinutes(2);
    LocalTime occupiedTrackUpperLimit = getDelayedDepartureTime().plusMinutes(2);
    
    validityManager.validateTrackParameter(track, occupiedTrackLowerLimit, occupiedTrackUpperLimit);
    
    if (track == ZERO || track == UNASSIGNED_TRACK_NUMBER) {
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
    return delayedDepartureTime;
  }
  
  public LocalTime getDelay() {
    return delay;
  }
  
  public String toString() {
    if (delay.equals(NO_DELAY)) {
      return String.format("Train number: %d%nDestination: %s%nLine: %s%nTrack: %d%nDeparture"
          + " Time: %s%nDelay: %s", getTrainNumber(), getDestination(), getLine(),
          getTrack(), getDepartureTime(), getDelay());
    }
    return String.format("Train number: %d%nDestination: %s%nLine: %s%nTrack: %d%nDeparture Time: "
            + "%s%nDelay: %s%nDelayed Departure Time: %s%n",
        getTrainNumber(), getDestination(), getLine(), getTrack(), getDepartureTime(), getDelay(),
        getDelayedDepartureTime());
  }
  
  public String toSingleLineString() {
    if (delay.equals(NO_DELAY)) {
      return String.format("| %-12s | %-18s | %-10s | %-24s | %-20s | %-10s | %-22s |",
          getTrainNumber(), getDestination(), getLine(), getTrack(), getDepartureTime(),
          getDelay(), "");
    }
    return String.format("| %-12s | %-18s | %-10s | %-24s | %-20s | %-10s | %-22s | ",
        getTrainNumber(), getDestination(), getLine(), getTrack(),
        getDepartureTime(), getDelay(), getDelayedDepartureTime());
  }
}