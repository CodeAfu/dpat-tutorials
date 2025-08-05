package com.ias.TutorialOne.travel.bookers;

import java.util.ArrayList;
import java.util.Date;

import com.ias.TutorialOne.travel.models.Hotel;

public class HotelBooker {

    private ArrayList<Hotel> hotels;
    
    public HotelBooker() {
    }

    public HotelBooker(ArrayList<Hotel> hotels) {
        this.hotels = hotels;
    }

    public void bookHotel(Hotel hotel) {
        if (hotels == null) {
            hotels = new ArrayList<>();
        }
        hotels.add(hotel);
        System.out.println("Hotel booked: " + hotel.getName() + " in " + hotel.getLocation() + " with rating " + hotel.getRating());
    }

    public ArrayList<Hotel> getHotels(Date from, Date to) {
        if (hotels == null || hotels.isEmpty()) {
            System.out.println("No hotels available.");
            return new ArrayList<>();
        }

        ArrayList<Hotel> availableHotels = new ArrayList<>();
        for (Hotel hotel : hotels) {
            if (hotel.getFrom() == null || hotel.getTo() == null) {
                continue; // Skip hotels without valid dates
            }

            if (hotel.getFrom().after(to) || hotel.getTo().before(from)) {
                continue; // Skip hotels that are outside the requested date range
            }
            
            // Didnt check all the logic here
            availableHotels.add(hotel);
        }

        return availableHotels;
    }
}
