package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

public class Train {

    public Train() {}

    public String setDepartureTime() {}
    public String getDepartureTime() {}

    public String getLine() {}

    public int getTrainNumber() {}

    public String getDestination() {}

    public int setTrack() {}
    public int getTrack() {
        if (track == 0) {
            return -1;
        } else {
            return track;
        }
    }

    public String setDelay() {}
    public String getDelay() {
        if (delay == 0) {
            return "";
        } else {
            return String.format("%d min", delay);
        }
    }

}
