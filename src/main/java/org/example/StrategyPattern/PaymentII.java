package org.example.StrategyPattern;

public class PaymentII {
    private PaymentStrategy paymentStrategy;

    public PaymentII(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay() {
        paymentStrategy.processPayment();
    }
}
