package com.ias.templatepattern;

public class NewCoffee extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("Brewing coffee...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding condiments to coffee...");
    }
}
