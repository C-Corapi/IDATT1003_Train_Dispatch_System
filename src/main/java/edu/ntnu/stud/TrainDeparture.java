package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

public class TrainDeparture {
    private final Multimap<Integer, Train> trains = ArrayListMultimap.create();

    public TrainDeparture(String time) {
        //make a multimap of trains, using Train objects as each train and its corresponding details
        for (int i = 0; i < 20; i++) {
            Train train = new Train();
            trains.put(train.getTrainNumber(), new Train());
        }
    }
    public String getDepartureTime() {
        //get the departure time of the train from the multimap
    }

    public String getLine() {}

    public int getTrainNumber() {}

    public String getDestination() {}

    public int getTrack() {
    }

    public String getDelay() {
    }

    public Train addDeparture() {
        //add a departure to the multimap by creating another instance of TRAIN
    }
}
