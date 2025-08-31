package com.ias.statepattern.strategy.tutorial.paymentoptions;

import com.ias.statepattern.strategy.tutorial.PaymentStrategy;

public class PayPal implements PaymentStrategy {

    @Override
    public void processPayment() {
        System.out.println("Processing Payment using PayPal...");
    }
    

}
