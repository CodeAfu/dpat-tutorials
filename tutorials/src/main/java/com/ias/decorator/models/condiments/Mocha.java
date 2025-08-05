package com.ias.decorator.models.condiments;

import com.ias.decorator.models.Beverage;
import com.ias.decorator.models.CondimentDecorator;

public class Mocha extends CondimentDecorator {

    Beverage beverage;
    
    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription();
    }

    @Override
    public double cost() {
        double cost = beverage.cost();
        switch (beverage.getSize()) {
            case TALL: return cost + 0.1;
            case GRANDE: return cost + 0.15;
            case VENTI: return cost + 0.2;
        }
        return cost;
    }
    
}
