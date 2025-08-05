package com.ias.decorator.models.coffee;

import com.ias.decorator.models.Beverage;

public class DarkRoast extends Beverage {
    
    double cost = 5.1;

    public DarkRoast() {
        super.description = "Dark Roast";
    }

    @Override
    public double cost() {
        return this.cost;
    }
}
