package com.ias.templatepattern;

public abstract class CaffeineBeverage {
    protected boolean wantsCondiments = true;

    public final void prepareRecipe() {
        brew();
        if (useCondiments()) {
            addCondiments();
        }
        pourInCup();
    }

    protected abstract void brew();
    protected abstract void addCondiments();

    protected boolean useCondiments() {
        return wantsCondiments;
    }

    protected void pourInCup() {
        System.out.println("Pouring in cup...");
    }

    public void setWantsCondiments(boolean wantsCondiments) {
        this.wantsCondiments = wantsCondiments;
    }

}
