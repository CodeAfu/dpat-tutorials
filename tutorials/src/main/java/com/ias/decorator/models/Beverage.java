package com.ias.decorator.models;

public abstract class Beverage {
    
    protected DrinkSize size = DrinkSize.TALL;
    protected String description = "N/A";
    
    public String getDescription() {
        return this.description;
    };

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
    }

    public abstract double cost();
}
