package com.ias.TutorialOne.travel.bookers;

import java.util.ArrayList;
import java.util.Date;

import com.ias.TutorialOne.travel.models.Train;

public class TrainBooker {
    
    private ArrayList<Train> trains;

    public TrainBooker() {
    }

    public TrainBooker(ArrayList<Train> trains) {
        this.trains = trains;
    }

    public void bookTrain(Train train) {
        if (trains == null) {
            trains = new ArrayList<>();
        }
        trains.add(train);
    }

    public ArrayList<Train> getTrains(Date from, Date to) {
        if (trains == null || trains.isEmpty()) {
            System.out.println("No trains available.");
            return new ArrayList<>();
        }

        ArrayList<Train> availableTrains = new ArrayList<>();
        for (Train train : trains) {
            if (train.getFrom() == null || train.getTo() == null) {
                continue; // Skip trains without valid dates
            }

            if (train.getFrom().after(to) || train.getTo().before(from)) {
                continue; // Skip trains that are outside the requested date range
            }
            
            // Didnt check all the logic here
            availableTrains.add(train);
        }

        return trains;
    }
}
