package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrainDeparture {
    private int trainNumber;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();
    Random random = new Random();

    public TrainDeparture(String time) {
        for (int i = 0; i < 20; i++) {
            Train train = new Train(0, "");
            setTrainNumber();

            // Check for conflicting departures.
            if (hasConflictingDeparture(train)) {
                i--;
                continue;
            }trains.put(getTrainNumber(), train);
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
        if(!trains.containsKey(trainNumber)) {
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

    public void displayTable() {

    }
}


