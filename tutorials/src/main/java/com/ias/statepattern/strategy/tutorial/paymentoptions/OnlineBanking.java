package com.ias.statepattern.strategy.tutorial.paymentoptions;

import com.ias.statepattern.strategy.tutorial.PaymentStrategy;

public class OnlineBanking implements PaymentStrategy {

    @Override
    public void processPayment() {
        System.out.println("Processing Payment via Online Banking...");
    }
    
}
