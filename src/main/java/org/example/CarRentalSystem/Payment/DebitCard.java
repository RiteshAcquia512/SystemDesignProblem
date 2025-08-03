package org.example.CarRentalSystem.Payment;

public class DebitCard implements PaymentStrategy {

    @Override
    public void processPayment(int days, int perDayRate) {
        int totalAmount = days * perDayRate;
        System.out.println("Processing debit card payment of " + totalAmount + " for " + days + " days.");
    }
}
