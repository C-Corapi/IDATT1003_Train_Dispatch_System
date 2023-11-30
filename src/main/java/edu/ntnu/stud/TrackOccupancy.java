package edu.ntnu.stud;

import java.time.*;
import java.util.*;
public class TrackOccupancy {
    public static HashMap<LocalTime, Integer> occupiedTracks = new HashMap<>();

    public static boolean checkForOccupiedTrack(int track, LocalTime lower_time_limit, LocalTime upper_time_limit) {
        for (Map.Entry<LocalTime, Integer> trainTrack : occupiedTracks.entrySet()) {
            LocalTime occupiedDepartureTime = trainTrack.getKey();
            if (occupiedDepartureTime.isAfter(lower_time_limit) && occupiedDepartureTime.isBefore(upper_time_limit)){
                if (trainTrack.getValue() == track) {
                    return true;
                }
            }
        }
        return false;
    }
}
