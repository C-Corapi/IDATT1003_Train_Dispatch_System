package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.time.LocalTime;

public class Display implements DisplayInterface {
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

    //public int compareTo(Train train) {
        //return 0;
    }
}
