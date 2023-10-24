package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.Scanner;

public class Operator {
    Departures departures;
    private static LocalTime time;

    public static String operatorMenu() {
        return "To make changes to the departure table, please select one of the options below\n" +
                "1. Display departure table" +
                "2. Add new departure\n" +
                "3. Assign track\n" +
                "4. Add delay to train\n" +
                "5. Find train based on train number\n" +
                "6. Find train based on destination\n" +
                "7. Change time\n" +
                "8. Exit program\n" +
                "\n-----------------------------------------------------\n";
    }

    public Operator(int hour, int minute) {
        time = LocalTime.of(hour, minute, 0);
        departures = new Departures();
    }

    public String getDisplay() { //Choice 1
        Display display = new Display();
        return display.getDisplay();
    }

    public void addDeparture(int delay, String destination, int track) { //Choice 2
        departures.addDeparture(delay, destination, track);
    }

    public void updateTrack(int TrainNumber, int track) { //Choice 3
        departures.updateTrack(TrainNumber, track);
    }

    public String getLine(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getLine();
    }

    public String getDestination(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDestination();
    }

    public void updateDelay(int trainNumber, int delay) throws IllegalArgumentException { //Choice 4
        if (!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } else if (delay < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        departures.trains.get(trainNumber).iterator().next().setDelay(delay);
    }

    public String getTrainfromNumber(int trainNumber) throws new IllegalArgumentException { //Choice 5
        if (!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } //use stream to filter
        //return trains.get(trainNumber).iterator().next().toString();
        return null;
    }

    public String getTrainsfromDestination(String destination) throws IllegalArgumentException { //Choice 6
        if (destination.isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty");
        } else if (!destinations.contains(destination)) {
            throw new IllegalArgumentException("Destination does not exist");
        } //use stream to filter
        return null;
    }
    public void updateTime(int newHour, int newMinute) { //Choice 7

        time = LocalTime.of(newHour, newMinute, 0);
    }

    public static LocalTime getTime() {
        return time;
    }
}

