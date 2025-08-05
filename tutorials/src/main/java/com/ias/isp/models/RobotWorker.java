package com.ias.isp.models;

public class RobotWorker implements Workable, Chargeable {

    @Override
    public void charge() {
        System.out.println("[Robot] Charging...");
    }

    @Override
    public void work() {
        System.out.println("[Robot] Working...");
    }
    
}
