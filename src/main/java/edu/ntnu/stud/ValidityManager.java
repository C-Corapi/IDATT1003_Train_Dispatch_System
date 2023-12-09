package edu.ntnu.stud;

import java.time.DateTimeException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Set;

public class ValidityManager {
  
  private static final int MAX_HOURS = 23;
  private static final int MAX_MINUTES = 59;
  private static final int ZERO = 0;
  private static final LocalTime NO_DELAY = LocalTime.of(0, 0);
  
  private final ArrayList<Integer> trainNumbers = new ArrayList<>();
  private final ArrayList<String> destinations = new ArrayList<>();
  private final HashMap<LocalTime, Integer> occupiedTracks = new HashMap<>();
  
  public ValidityManager() {
    resetCollections();
  }
  
  public void resetCollections() {
    getOccupiedTracks().clear();
    getTrainNumbers().clear();
    getDestinations().clear();
  }
  
  public void validateTimeParameter(LocalTime time)
      throws IllegalArgumentException {
    if (time.isBefore(LocalTime.of(ZERO, ZERO)) || time.isAfter(LocalTime
        .of(MAX_HOURS, MAX_MINUTES))) {
      throw new IllegalArgumentException("Departure time " + time + " is invalid, "
          + "it must be between 00:00 and 23:59");
    }
  }
  public void validateTrainNumberParameter(int trainNumber, String context)
      throws IllegalArgumentException {
    if (trainNumber <= ZERO) {
      throw new IllegalArgumentException("Train number cannot be less than or equal to 0");
    } else if (context.equalsIgnoreCase("initial") && checkTrainNumberIsTaken(trainNumber)) {
      throw new IllegalArgumentException("Train with number " + trainNumber + " already exists");
    } else if (context.equalsIgnoreCase("later") && !checkTrainNumberIsTaken(trainNumber)) {
      throw new IllegalArgumentException("Train with number " + trainNumber + " does not exist");
    }
  }
  
  public void validateDestinationParameter(String destination, String context)
      throws IllegalArgumentException {
    if (destination.isEmpty() || destination.isBlank()) {
      throw new IllegalArgumentException("Destination cannot be null or blank");
    } else if (context.equalsIgnoreCase("later") && !checkIfDestinationIsInUse(destination)) {
      throw new IllegalArgumentException("Train with destination " + destination
          + " does not exist");
    }
  }
  
  public void validateLineParameter(TrainLines line) throws IllegalArgumentException {
    if (line == null) {
      throw new IllegalArgumentException("Line cannot be null");
    }
    Set<TrainLines> validLines = EnumSet.allOf(TrainLines.class);
    
    if (!validLines.contains(line)) {
      throw new IllegalArgumentException("Line " + line + " is not a valid line or "
          + "does not run through this train station");
    }
  }
  
  public void validateDepartureTimeParameter(LocalTime departureTime)
      throws DateTimeException {
    if (departureTime.isBefore(LocalTime.of(ZERO, ZERO)) || departureTime.isAfter(LocalTime
        .of(MAX_HOURS, MAX_MINUTES))) {
      throw new DateTimeException("Departure time " + departureTime + " is invalid, "
          + "it must be between 00:00 and 23:59");
    }
  }
  
  public void validateDelayParameter(LocalTime delay, LocalTime previousDepartureTime)
      throws IllegalArgumentException, DateTimeException {
    if (delay == null || delay.isBefore(NO_DELAY)) {
      throw new IllegalArgumentException("The delay must be greater than or equal to 0");
    }
    long totalDelayMinutes = delay.getHour() * 60 + delay.getMinute();
    long totalDepartureMinutes = previousDepartureTime.getHour() * 60 + previousDepartureTime.getMinute();
    long updatedDepartureMinutes = totalDepartureMinutes + totalDelayMinutes;
    
    if (updatedDepartureMinutes > 23 * 60 + 59) {
      throw new DateTimeException("The delay " + delay
          + " cannot make departure time exceed 23:59");
    }
  }
  
  public void validateTrackParameter(int track, LocalTime occupiedTrackLowerLimit, LocalTime
      occupiedTrackUpperLimit) throws IllegalArgumentException {
    if (track < ZERO) {
      throw new IllegalArgumentException("Invalid track number: " + track);
    } else if (checkIfTrackIsOccupied(track, occupiedTrackLowerLimit,
        occupiedTrackUpperLimit)) {
      throw new IllegalArgumentException("Track " + track + " is already occupied");
    }
  }
  
  public void removeOccupiedTrack(LocalTime departureTime, int track) {
    getOccupiedTracks().remove(departureTime, track);
  }
  
  public boolean checkIfTrackIsOccupied(int track, LocalTime lowerTimeLimit,
                                              LocalTime upperTimeLimit) {
    return getOccupiedTracks().keySet().stream()
        .filter(departureTime -> departureTime.isAfter(lowerTimeLimit)
            && departureTime.isBefore(upperTimeLimit))
        .anyMatch(departureTime -> getOccupiedTracks().get(departureTime) == track);
  }
  
  public boolean checkTrainNumberIsTaken(int trainNumber) {
    return getTrainNumbers().contains(trainNumber);
  }
  
  public boolean checkIfDestinationIsInUse(String destination) {
    return getDestinations().contains(destination);
  }
  
  public ArrayList<Integer> getTrainNumbers() {
    return trainNumbers;
  }
  
  public ArrayList<String> getDestinations() {
    return destinations;
  }
  
  public HashMap<LocalTime, Integer> getOccupiedTracks() {
    return occupiedTracks;
  }
  
  public void addTrainNumber(int trainNumber) {
    getTrainNumbers().add(trainNumber);
  }
  
  
  public void addDestination(String destination) {
    getDestinations().add(destination);
  }
  
  public void addOccupiedTrack(LocalTime departureTime, int track) {
    getOccupiedTracks().put(departureTime, track);
  }
}

