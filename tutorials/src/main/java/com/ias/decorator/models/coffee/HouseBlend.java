package com.ias.decorator.models.coffee;

import com.ias.decorator.models.Beverage;

public class HouseBlend extends Beverage {

    double cost = 1.2;

    public HouseBlend() {
        super.description = "House Blend";
    }

    @Override
    public double cost() {
        return this.cost;
    }
}
