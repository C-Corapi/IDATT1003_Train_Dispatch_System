package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.time.LocalTime;

public class TrainDeparture{
    private LocalTime time;
    private int trainNumber;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final List<Integer> occupiedTracks = new ArrayList<Integer>();
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();
    Random random = new Random();

    public TrainDeparture(int hour, int minute) {
        time = LocalTime.of(hour, minute, 0);
        for (int i = 0; i < 20; i++) {
            Train train = new Train(0, "", 0);
            setTrainNumber();

            if (hasConflictingDeparture(train)) {
                i--;
                continue;
            }
            trains.put(getTrainNumber(), train);
        }
    }

    private boolean hasConflictingDeparture(Train newTrain) {
        for (Train existingTrain : trains.values()) {
            if (existingTrain.getDepartureTime().equals(newTrain.getDepartureTime()) &&
                    existingTrain.getLine().equals(newTrain.getLine()) &&
                    existingTrain.getDestination().equals(newTrain.getDestination())) {
                return true;
            }
        }
        return false;
    }

    public void updateTime(int newHour, int newMinute) {
        time = LocalTime.of(newHour, newMinute, 0);
    }

    public void setTrainNumber() {
        this.trainNumber = random.nextInt(200) + 10;
        if (trainNumbers.contains(this.trainNumber)) {
            setTrainNumber();
        } else {
            trainNumbers.add(this.trainNumber);
        }
    }
    public int getTrainNumber() {
        return this.trainNumber;
    }

    public LocalTime getTime() {
        return this.time;
    } LocalTime getDepartureTime(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDepartureTime();
    }

    public String getLine(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getLine();
    }

    public String getDestination(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDestination();
    }

    public void updateTrack(int TrainNumber, int track) {
        trains.get(trainNumber).iterator().next().setTrack(track);
    }
    public int getTrack(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getTrack();
    }

    public void updateDelay(int trainNumber, int delay) throws IllegalArgumentException {
        if (!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } else if (delay < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        trains.get(trainNumber).iterator().next().setDelay(delay);
    }
    public int getDelay(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDelay();
    }

    public void addDeparture(int delay, String destination, int track) {
        Train train = new Train(delay, destination, track);
        setTrainNumber();
        trains.put(getTrainNumber(), train);
    }

    public String getTrainfromNumber(trainNumber) throws new IllegalArgumentException {
        if (!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } //use stream to filter
        return trains.get(trainNumber).iterator().next().toString();
    }

    public String getTrainsfromDestination(String destination) throws IllegalArgumentException {
        if (destination.isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty");
        } else if (!destinations.contains(destination)) {
            throw new IllegalArgumentException("Destination does not exist");
        } //use stream to filter
    }

    public String displayTable() { //Fix spacing
        StringBuilder display = new StringBuilder();
        display.append("Train\tDeparture\tLine\tDestination\tTrack\tDelay\n");
        display.append("-----------------------------------------------------\n");

        for (int trainNumber : getAvailableTrains().keySet()) {
            display.append(trainNumber).append("\t");
            display.append(getDepartureTime(trainNumber)).append("\t");
            display.append(getLine(trainNumber)).append("\t");
            display.append(getDestination(trainNumber)).append("\t");
            display.append(getTrack(trainNumber)).append("\t");
            display.append(getDelay(trainNumber)).append("\n");
        } display.append("\n-----------------------------------------------------\n");
        return display.toString();
    }
    public String getDisplayTable() {
        return DisplayInterface.displayTable();
    }
}


