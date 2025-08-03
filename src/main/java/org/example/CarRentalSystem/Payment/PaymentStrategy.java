package org.example.CarRentalSystem.Payment;

public interface PaymentStrategy {
    void processPayment(int days, int perDayRate);
}
