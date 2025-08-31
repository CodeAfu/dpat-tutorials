package com.ias.statepattern.strategy.tutorial.paymentoptions;

import com.ias.statepattern.strategy.tutorial.PaymentStrategy;

public class CreditCard  implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing Payment using Credit Card...");
    }
}
