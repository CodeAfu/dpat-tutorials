package com.ias.decorator.models.coffee;

import com.ias.decorator.models.Beverage;

public class Decaf extends Beverage {
    
    double cost = 2.33;

    public Decaf() {
        super.description = "Decaf";
    }

    @Override
    public double cost() {
        return this.cost;
    }
}
