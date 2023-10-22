package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrainDeparture {
    private int delay;
    private int trainNumber;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();
    Random random = new Random();

    public TrainDeparture(String time) {
        //make a multimap of trains, using Train objects as each train and its corresponding details
        for (int i = 0; i < 20; i++) {
            Train train = new Train(0);
            setTrainNumber();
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

    public String getDepartureTime(int trainNumber) throws {
        if(!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        return Integer.toString(trainNumber).getValue(getDepartureTime());
        //get the departure time of the train from the multimap
    }

    public String getLine(int trainNumber) throws IllegalArgumentException{
        if(!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
    }
        return Integer.toString(trainNumber).getLine();
    }


    public String getDestination(int trainNumber) throws IllegalArgumentException {
        if(!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
    }
        return Integer.toString(trainNumber).getDestination();
    }

    public int getTrack(int trainNumber) throws IllegalArgumentException {
        if(!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        return Integer.toString(trainNumber).getTrack();
    }

    public void setDelay(int trainNumber, int delay) throws IllegalArgumentException {
        if(!trains.containsKey(trainNumber)) {
            throw new IllegalArgumentException("Train number does not exist");
        } else if (delay < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        this.delay = delay;
        Integer.toString(trainNumber).updateDelay(delay);
    }
    public int getDelay(int trainNumber) throws IllegalArgumentException {
            if(!trains.containsKey(trainNumber)) {
                throw new IllegalArgumentException("Train number does not exist");{
        return this.delay;
    }

    public Train addDeparture(String destination) {
        Train train = new Train(0);
        trains.put(getTrainNumber(), train);
        if (!destination.isEmpty()) {
            train.setDestination(destination);
        }
        //add a departure to the multimap by creating another instance of TRAIN
    }
}
