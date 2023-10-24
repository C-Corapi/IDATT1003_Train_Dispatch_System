package edu.ntnu.stud;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.time.LocalTime;
public interface DisplayInterface {
    public Multimap<Integer, Train> removeDepartedTrains(Multimap<Integer, Train> trains, LocalTime time);

    public int compareTo (Train train);
}