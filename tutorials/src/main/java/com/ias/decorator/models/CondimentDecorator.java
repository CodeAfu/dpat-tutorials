package com.ias.decorator.models;

public abstract class CondimentDecorator extends Beverage {
    public abstract String getDescription();

    public DrinkSize getSize() {
        return super.getSize();
    }
}
