package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.time.LocalTime;

public class Departures {
    private int trainNumber;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final List<Integer> occupiedTracks = new ArrayList<Integer>();
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();
    Random random = new Random();

    public Departures() {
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
    public  LocalTime getDepartureTime(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getDepartureTime();
    }


    public void updateTrack(int TrainNumber, int track) {
        trains.get(trainNumber).iterator().next().setTrack(track);
    }
    public int getTrack(int trainNumber) {
        return trains.get(trainNumber).iterator().next().getTrack();
    }


    public void addDeparture(int delay, String destination, int track) {
        Train train = new Train(delay, destination, track);
        setTrainNumber();
        trains.put(getTrainNumber(), train);
    }

    public String getTrainFromNumber(int trainNumber) throws IllegalArgumentException {
        if (!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } //use stream to filter
        //return trains.get(trainNumber).iterator().next().toString();
        return null;
    }

    public String getTrainsFromDestination(String destination) throws IllegalArgumentException {
        if (destination.isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty");
        } else if (!destinations.contains(destination)) {
            throw new IllegalArgumentException("Destination does not exist");
        } //use stream to filter

        return null;
    }
}


