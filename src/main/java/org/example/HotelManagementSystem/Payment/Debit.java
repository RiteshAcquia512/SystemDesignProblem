package org.example.HotelManagementSystem.Payment;

public class Debit implements PaymentMode {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing debit card payment of: $" + amount);
    }

    @Override
    public String toString() {
        return "Debit Card Payment";
    }
}
