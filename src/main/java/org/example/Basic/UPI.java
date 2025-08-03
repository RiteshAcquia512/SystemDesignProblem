package org.example.Basic;

public class UPI implements PaymentMethod {
    private String upiId;

    UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay() {
        System.out.println("UPI payment"+upiId);
    }
}
