package org.example.HotelManagementSystem.Payment;

public class Cash implements PaymentMode {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing cash payment of: $" + amount);
    }

    @Override
    public String toString() {
        return "Cash Payment";
    }
}
