package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.time.LocalTime;

public class Display implements Comparable<Train>{

    public LocalTime getTime() {
        return Operator.getTime();
    }
    public Multimap<Integer, Train> removeDepartedTrains(Multimap<Integer, Train> trains, LocalTime time) {
        Multimap<Integer, Train> availableTrains = ArrayListMultimap.create();
        for (int trainNumber : trains.keySet()) {
            int trainHour = trains.get(trainNumber).iterator().next().getDepartureTime().getHour();
            int trainMinute = trains.get(trainNumber).iterator().next().getDepartureTime().getMinute();

            if (time.getHour() < trainHour) {
                availableTrains.put(trainNumber, trains.get(trainNumber).iterator().next());
            } else if (time.getHour() == trainHour && time.getMinute() <= trainMinute) {
                availableTrains.put(trainNumber, trains.get(trainNumber).iterator().next());
            }
        }
        return availableTrains;
    }

    public int compareTo(Train firstTrain, Train secondTrain) {
        return firstTrain.getDepartureTime().compareTo(secondTrain.getDepartureTime();
    }

    public  Multimap<Integer, Train> reorderTrains() {}

    public String DepartureTable() {
        Multimap<Integer, Train> availableTrains = removeDepartedTrains(Operator.getTrains(), getTime());
        String table = "Train number\tDeparture time\t\tLine\t\tDestination\t\tTrack\n";
        for (int trainNumber : availableTrains.keySet()) {
            table += trainNumber + "\t\t\t" + availableTrains.get(trainNumber).iterator().next().getDepartureTime() + "\t\t\t" +
                    availableTrains.get(trainNumber).iterator().next().getLine() + "\t\t\t" +
                    availableTrains.get(trainNumber).iterator().next().getDestination() + "\t\t\t" +
                    availableTrains.get(trainNumber).iterator().next().getTrack() + "\n";
        }
        return table;
    }
}
