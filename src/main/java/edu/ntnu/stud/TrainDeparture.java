package edu.ntnu.stud;

public class TrainDeparture {
    public String getDepartureTime() {}

    public String getLine() {}

    public int getTrainNumber() {}

    public String getDestination() {}

    public int getTrack() {
        if (track == 0) {
            return -1;
        } else {
            return track;
        }
    }

    public String getDelay() {
        if (delay == 0) {
            return "";
        } else {
            return String.format("%d min", delay);
        }
    }

    public Train addDeparture() {}
}
