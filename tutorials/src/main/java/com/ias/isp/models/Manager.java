package com.ias.isp.models;

public class Manager {
    Workable worker;
    Chargeable chargeHandler;
    Feedable foodHandler; // ?

    public void setWorker(Workable worker) {
        this.worker = worker;
    }

    public void setChargeHandler(Chargeable chargeHandler) {
        this.chargeHandler = chargeHandler;
    }

    public void setFoodHandler(Feedable foodHandler) {
        this.foodHandler = foodHandler;
    }

    public void manageWorker() {
        worker.work();
    }

    public void manageChargeHandler() {
        chargeHandler.charge();
    }

    public void manageFoodHandler() {
        foodHandler.eat();
    }
}
