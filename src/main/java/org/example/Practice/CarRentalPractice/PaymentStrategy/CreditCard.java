package org.example.Practice.CarRentalPractice.PaymentStrategy;

public class CreditCard implements PaymentStrategy {

    @Override
    public void processPayment(int totalAmount) {
        System.out.println("Processing credit card payment of " + totalAmount);
    }
}
