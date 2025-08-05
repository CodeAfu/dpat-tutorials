package com.ias.decorator.models.coffee;

import com.ias.decorator.models.Beverage;

public class Espresso extends Beverage {
    
    double cost = 5;

    public Espresso() {
        super.description = "Espresso";
    }

    @Override
    public double cost() {
        return this.cost;
    }
}
