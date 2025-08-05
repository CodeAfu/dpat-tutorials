package com.ias.TutorialOne.travel.models;

import java.util.Date;

public class Flight implements Travel {
    
    private int id;
    private String flightNumber;
    private String destination;
    private int duration;
    private Date from;
    private Date to;

    public Flight(String flightNumber, String destination, int duration) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.duration = duration;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

        public Date getFrom() {
        return from;
    }

    public void setFrom(Date from) {
        this.from = from;
    }

    public Date getTo() {
        return to;
    }

    public void setTo(Date to) {
        this.to = to;
    }
}
