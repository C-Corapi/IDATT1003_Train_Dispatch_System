package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.*;

public class TrainDeparture {

    private final String destination;
    private final TrainLine line;
    private int track;
    private final LocalTime departureTime;
    private LocalTime newDepartureTime;
    private int delay;
    private static final int MAX_HOURS = 23;
    private static final int MAX_MINUTES = 59;
    private static final int ZERO = 0;
    private static final int UNASSIGNED_TRACK_NUMBER = -1;

    public TrainDeparture(String destination, TrainLine line, int track, LocalTime departureTime, int delay) {
        validateDestination(destination);
        validateLine(line);
        validateDepartureTime(departureTime);
        setTrack(track);
        setDelay(delay);

        this.destination = destination;
        this.line = line;
        this.departureTime = departureTime;
        this.newDepartureTime = getDepartureTime();
    }

    private void validateDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination cannot be null or blank");
        }
    }

    private void validateLine(TrainLine line) throws IllegalArgumentException {
        if (line == null) {
            throw new IllegalArgumentException("Line cannot be null");
        }
        Set<TrainLine> validLines = EnumSet.allOf(TrainLine.class);
        if (!validLines.contains(line)) {
            throw new IllegalArgumentException("Line must be a valid train line");
        }
    }

    public void setTrack(int track) throws IllegalArgumentException {
        LocalTime OCCUPIED_TRACK_LOWER_TIME_LIMIT = departureTime.minusMinutes(4);
        LocalTime OCCUPIED_TRACK_UPPER_TIME_LIMIT = newDepartureTime.plusMinutes(3);

        if (track < ZERO) {
            throw new IllegalArgumentException("Invalid track number");
        } else if (TrackOccupancy.checkForOccupiedTrack(track, OCCUPIED_TRACK_LOWER_TIME_LIMIT, OCCUPIED_TRACK_UPPER_TIME_LIMIT)) {
            throw new IllegalArgumentException("Track is already occupied");
        } else if (track == ZERO) {
            this.track = UNASSIGNED_TRACK_NUMBER;
        }else {
            this.track = track;
            TrackOccupancy.occupiedTracks.put(getDepartureTime(), track);
        }
    }

    private void validateDepartureTime(LocalTime departureTime) throws IllegalArgumentException {
        if (departureTime.isBefore(LocalTime.of(ZERO, ZERO)) || departureTime.isAfter(LocalTime.of(MAX_HOURS, MAX_MINUTES))) {
            throw new IllegalArgumentException("Departure time must be between 00:00 and 23:59");
        }
    }

    private void updateDepartureTime(int delay) {
           this.newDepartureTime = getNewDepartureTime().plusMinutes(delay);
    }

   public void setDelay(int delay) throws IllegalArgumentException{
        if (delay < ZERO) {
            throw new IllegalArgumentException("The delay must be greater than or equal to 0");
        } else if (getNewDepartureTime().plusMinutes(delay).isAfter(LocalTime.of(MAX_HOURS, MAX_MINUTES))){
           throw new IllegalArgumentException("The delay" + delay + " cannot make departure time exceed 23:59");
       } this.delay += delay;
        updateDepartureTime(delay);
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

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public LocalTime getNewDepartureTime() {
        return newDepartureTime;
    }

    public int getDelay() {
        return delay;
    }

    public String toString() {
        return "Destination: " + getDestination() + ", " +
                "\nLine: " + getLine() + ", " +
                "\nTrack: " + getTrack() + ", " +
                "\nDeparture time: " + getDepartureTime() + ", " +
                "\nDelay: " + getDelay();
    }
}