package org.example.Practice.CarRentalPractice.PaymentStrategy;

public class DebitCard implements PaymentStrategy {

    @Override
    public void processPayment(int totalAmount) {
        System.out.println("Processing Debit card payment of " + totalAmount);
    }
}
