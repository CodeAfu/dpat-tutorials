package com.ias.templatepattern;

public class NewTea extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("Brewing tea...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding condiments to tea..");
    }
}
