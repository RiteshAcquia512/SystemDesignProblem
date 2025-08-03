package org.example.CarRentalSystem.Payment;

public class CreditCard implements PaymentStrategy {

    @Override
    public void processPayment(int days, int perDayRate) {
        int totalAmount = days * perDayRate;
        System.out.println("Processing credit card payment of " + totalAmount + " for " + days + " days.");
    }
}
