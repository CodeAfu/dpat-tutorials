package com.ias.statepattern.strategy.tutorial;

import com.ias.statepattern.strategy.tutorial.paymentoptions.CreditCard;
import com.ias.statepattern.strategy.tutorial.paymentoptions.OnlineBanking;
import com.ias.statepattern.strategy.tutorial.paymentoptions.PayPal;

public class PaymentHandler {
    private PaymentStrategy paymentStrategy;

    public void pay() {
        paymentStrategy.processPayment();
    }

    public void setPaymentStrategy(PaymentMethod method) {
        switch (method) {
        case CREDIT_CARD:
            paymentStrategy = new CreditCard();
            break;
        case ONLINE_BANKING:
            paymentStrategy = new OnlineBanking();
            break;
        case PAYPAL:
            paymentStrategy = new PayPal();
            break;
        default:
            break;
        }    }
}
