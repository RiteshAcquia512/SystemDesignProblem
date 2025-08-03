package org.example.StrategyPattern;

public class DebitCard implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment using Debit Card");
    }
}
