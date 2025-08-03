package org.example.HotelManagementSystem.Payment;

public class Credit implements PaymentMode {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of: $" + amount);
    }

    @Override
    public String toString() {
        return "Credit Card Payment";
    }
}
