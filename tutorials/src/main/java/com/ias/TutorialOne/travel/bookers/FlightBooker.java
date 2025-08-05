package com.ias.TutorialOne.travel.bookers;

import java.util.ArrayList;
import java.util.Date;

import com.ias.TutorialOne.travel.models.Flight;

public class FlightBooker {

    private ArrayList<Flight> flights;

    public FlightBooker() {
    }

    public FlightBooker(ArrayList<Flight> flights) {
        this.flights = flights;
    }

    public void bookFlight(Flight flight) {
        if (flights == null) {
            flights = new ArrayList<>();
        }
        flights.add(flight);
        System.out.println("Flight booked: " + flight.getFlightNumber() + " to " + flight.getDestination());
    }

    public ArrayList<Flight> getFlights(Date from, Date to) {
        if (flights == null || flights.isEmpty()) {
            System.out.println("No flights available.");
            return new ArrayList<>();
        }

        ArrayList<Flight> availableFlights = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.getFrom() == null || flight.getTo() == null) {
                continue; // Skip flights without valid dates
            }

            if (flight.getFrom().after(to) || flight.getTo().before(from)) {
                continue; // Skip flights that are outside the requested date range
            }
            
            // Didnt check all the logic here
            availableFlights.add(flight);
        }

        return availableFlights;
    }
}
