
package com.ias.TutorialOne.travel.models;

import java.util.Date;

public class Train implements Travel {

    private int id;
    private String name;
    private int speed;
    private Date from;
    private Date to;

    public Train(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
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

    public int getId() {
        return id;
    }


}