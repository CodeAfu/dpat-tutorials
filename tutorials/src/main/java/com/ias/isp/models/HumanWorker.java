package com.ias.isp.models;

public class HumanWorker implements Workable, Feedable {

    @Override
    public void eat() {
        System.out.println("[Human] Eating...");
    }

    @Override
    public void work() {
        System.out.println("[Human] Working...");
    }
    
}
