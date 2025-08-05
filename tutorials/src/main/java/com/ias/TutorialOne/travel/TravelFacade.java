package com.ias.TutorialOne.travel;

import java.util.ArrayList;
import java.util.Date;

import com.ias.TutorialOne.travel.bookers.FlightBooker;
import com.ias.TutorialOne.travel.bookers.HotelBooker;
import com.ias.TutorialOne.travel.bookers.TrainBooker;
import com.ias.TutorialOne.travel.models.Travel;

public class TravelFacade {

    private HotelBooker hotelBooker;
    private FlightBooker flightBooker;
    private TrainBooker trainBooker;

    public ArrayList<Travel> getHotelAndFlight(Date from, Date to) {
        ArrayList<Travel> travels = new ArrayList<>();

        if (hotelBooker != null) {
            travels.addAll(hotelBooker.getHotels(from, to));
        }

        if (flightBooker != null) {
            travels.addAll(flightBooker.getFlights(from, to));
        }

        return travels;
    }

    public ArrayList<Travel> getTrainAndFlight(Date from, Date to) {
        ArrayList<Travel> travels = new ArrayList<>();

        if (trainBooker != null) {
            travels.addAll(trainBooker.getTrains(from, to));
        }

        if (flightBooker != null) {
            travels.addAll(flightBooker.getFlights(from, to));
        }

        return travels;
    }
}
