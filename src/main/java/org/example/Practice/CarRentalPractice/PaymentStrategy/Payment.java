package org.example.Practice.CarRentalPractice.PaymentStrategy;

public class Payment {
    private PaymentStrategy paymentStrategy;

    public Payment(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment(int perDayRate) {
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("Payment strategy cannot be null");
        }
        paymentStrategy.processPayment(perDayRate);
    }
}
