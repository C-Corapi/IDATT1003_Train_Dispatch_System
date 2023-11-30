package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;

public class AvailabilityManager {
  private static HashMap<LocalTime, Integer> occupiedTracks;
  private static ArrayList<Integer> trainNumbers;
  private static ArrayList<String> destinations;
  
  public AvailabilityManager() {
    occupiedTracks = new HashMap<>();
    trainNumbers = new ArrayList<>();
    destinations = new ArrayList<>();
  }
  
  public static void addOccupiedTrack(LocalTime departureTime, int track) {
    occupiedTracks.put(departureTime, track);
  }
  
  public static boolean checkForOccupiedTrack(int track, LocalTime lowerTimeLimit,
                                              LocalTime upperTimeLimit) {
    return occupiedTracks.keySet().stream()
        .filter(departureTime -> departureTime.isAfter(lowerTimeLimit)
        && departureTime.isBefore(upperTimeLimit))
        .anyMatch(departureTime -> occupiedTracks.get(departureTime) == track);
  }
  
  public static void addTrainNumber(int trainNumber) {
    trainNumbers.add(trainNumber);
  }
  
  public static boolean checkForTakenTrainNumber(int trainNumber) {
    return trainNumbers.contains(trainNumber);
  }
  
  public static void addDestination(String destination) {
    destinations.add(destination);
  }
  
  public static boolean checkIfDestinationExists(String destination) {
    return destinations.contains(destination);
  }
}
