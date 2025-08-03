package org.example.StrategyPattern;

public class CreditCard implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment using Credit Card");
    }
}
