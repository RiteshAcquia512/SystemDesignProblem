package org.example.BehaviouralDP.StrategyPattern;


public class StragetyPtEx {
    public static void main(String[] args) {
        // Create a context with a specific strategy

        PaymentStrategy paymentStrategy = new DebitCard();
        paymentStrategy.pay(1000);


    }
}
