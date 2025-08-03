package org.example.HotelManagementSystem.Payment;

public class Payment {
    private PaymentMode paymentMode;

    public Payment(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void processPayment(double amount) {
        if (paymentMode != null) {
            paymentMode.processPayment(amount);
        } else {
            System.out.println("No payment mode selected.");
        }
    }

    @Override
    public String toString() {
        return "Payment using: " + (paymentMode != null ? paymentMode.toString() : "No payment mode selected");
    }
}
