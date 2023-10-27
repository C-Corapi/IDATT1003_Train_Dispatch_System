package edu.ntnu.stud;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
import java.util.Random;

public class Information {
    Random random = new Random();
    private static final List<LocalTime> times = new ArrayList<>();
    private static final List<Integer> trainNumbers = new ArrayList<Integer>();
    private static final List<Integer> tracks = new ArrayList<>();
    private static List<String> lines = new ArrayList<>();
    private List<String> destinations;

    public Information() {
        generateTimes();
        generateTrainNumbers();
        generateTracks();
        generateLines();
        generateDestinations();
    }

    public void generateTimes() {
        for (int i = 0; i <=24; i++) {
            for (int j = 0; j <= 60; j++) {
                times.add(LocalTime.of(i, j));
            }
        }
    }
    public List<LocalTime> getTimes() {
        return times;
    }

    public void generateTrainNumbers() {
        for (int i = 0; i < times.size(); i++) {
            int trainNumber = random.nextInt(200) + 10;
            if (trainNumbers.contains(trainNumber)) {
                generateTrainNumbers();
            } else {
                trainNumbers.add(trainNumber);
            }
        }
    }
    public List<Integer> getTrainNumbers() {
        return trainNumbers;
    }
    public void generateTracks() {
        for (int i = 0; i < times.size(); i++) {
            int track = random.nextInt(200) + 10;
            if (tracks.contains(track)) {
                generateTracks();
            } else {
                tracks.add(track);
            }
        }
    }
    public List<Integer> getTracks() {
            return tracks;
    }

    public void generateLines() {
        lines = List.of("A1", "B2", "C3", "D4");
    }
    public List<String> getLines() {
        return lines;
    }

    public void generateDestinations() {
        destinations = List.of("Paris", "London", "Rome", "Barcelona", "Berlin",
                "Amsterdam", "Vienna", "Zurich", "Prague", "Budapest",
                "Athens", "Stockholm", "Warsaw", "Lisbon", "Brussels",
                "Copenhagen", "Helsinki", "Dublin", "Krakow"
            );
    }
    public void addToDestinations(String destination) {
        destinations.add(destination);
    }
    public List<String> getDestinations() {
        return destinations;
    }
}
