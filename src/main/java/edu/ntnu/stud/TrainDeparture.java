package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.time.LocalTime;

public class TrainDeparture {
    private LocalTime time;
    private int trainNumber;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();
    Random random = new Random();

    public TrainDeparture(int hour, int minute) {
        time = LocalTime.of(hour, minute, 0);
        for (int i = 0; i < 20; i++) {
            Train train = new Train(0, "");
            setTrainNumber();

            // Check for conflicting departures.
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

    public String getDepartureTime(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDepartureTime();
    }

    public String getLine(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getLine();
    }

    public String getDestination(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDestination();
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

    public void addDeparture(int delay, String destination) {
        Train train = new Train(delay, destination);
        trains.put(getTrainNumber(), train);
        if (!destination.isEmpty()) {
            train.setDestination(destination);
        }
    }

    public Multimap<Integer, Train> removeDepartedTrains() {
        Multimap<Integer, Train> availableTrains = ArrayListMultimap.create();
        for (int trainNumber : trains.keySet()) {
            String[] splitTrainTime = trains.get(trainNumber).iterator().next().getDepartureTime().split(":");
            int trainHour = Integer.parseInt(splitTrainTime[0]);
            int trainMinute = Integer.parseInt(splitTrainTime[1]);
            if (time.getHour() < trainHour) {
                availableTrains.put(trainNumber, trains.get(trainNumber).iterator().next());
            } else if (time.getHour() == trainHour && time.getMinute() <= trainMinute) {
                availableTrains.put(trainNumber, trains.get(trainNumber).iterator().next());
            } //reorder based on departure time
        }
        return availableTrains;
    }

    public String displayTable() {
        StringBuilder displayTable = new StringBuilder();
        displayTable.append("Train\tDeparture\tLine\tDestination\tTrack\tDelay\n");
        displayTable.append("-----------------------------------------------------\n");

        for (int trainNumber : removeDepartedTrains().keySet()) {
            displayTable.append(trainNumber).append("\t");
            displayTable.append(getDepartureTime(trainNumber)).append("\t");
            displayTable.append(getLine(trainNumber)).append("\t");
            displayTable.append(getDestination(trainNumber)).append("\t");
            displayTable.append(getTrack(trainNumber)).append("\t");
            displayTable.append(getDelay(trainNumber)).append("\n");
        } displayTable.append("\n-----------------------------------------------------\n");
        //Fix spacing

        return displayTable.toString();
    }
}


