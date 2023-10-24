package edu.ntnu.stud;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Train {
    private String departureTime;
    private String line;
    private String destination;
    private int track;
    private int delay;
    private final List<Integer> trainNumbers = new ArrayList<Integer>();
    private final List<Integer> tracks = new ArrayList<>();
    Random random = new Random();

    public Train(int delay, String destination) {
        //combine all the details to make a train object
        setDepartureTime();
        setLine();
        setDestination(destination);
        setTrack();
        setDelay(delay);
    }

    public void setDepartureTime() {
        Random random = new Random();
        int hour = random.nextInt(24);
        int minute = random.nextInt(60);
        if (getDelay() != 0) {
            if (getDelay() + minute > 60) {
                hour += 1;
                minute = getDelay() + minute - 60;
            } else {
                minute += getDelay();
            }
        }
        this.departureTime = String.format("%02d:%02d", hour, minute);
    }
    public void updateDepartureTime() {
        String[] time = getDepartureTime().split(":");
        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);
        if (getDelay() + minute > 60) {
            hour += 1;
            minute = getDelay() + minute - 60;
        } else {
            minute += getDelay();
        }
        this.departureTime = String.format("%02d:%02d", hour, minute);
        }
    public String getDepartureTime() {
        return this.departureTime;
    }

    public void setLine() {
        List<String> lines = List.of("A1", "B2", "C3", "D4");
        this.line = lines.get(random.nextInt(lines.size()));
    }
    public String getLine() {
        return this.line;
    }

    public void setDestination(String destination){
        List<String> destinations = List.of(
                "Paris", "London", "Rome", "Barcelona", "Berlin",
                "Amsterdam", "Vienna", "Zurich", "Prague", "Budapest",
                "Athens", "Stockholm", "Warsaw", "Lisbon", "Brussels",
                "Copenhagen", "Helsinki", "Dublin", "Krakow"
        );
        if (!destination.isEmpty()){
            this.destination = destination;
        }
        this.destination = destinations.get(random.nextInt(destinations.size()));
    }
    public String getDestination() {
        return this.destination;
    }

    public void setTrack() {
        this.track = random.nextInt(30) + 1;
        if (tracks.contains(this.track)) {
            setTrack();
        } else {
            tracks.add(this.track);
        }
    }
    public int getTrack() {
        return this.track;
    }

    public void setDelay(int newDelay){
        this.delay += newDelay;
        updateDepartureTime();
    }
    public int getDelay() {
        return this.delay;
    }
}

