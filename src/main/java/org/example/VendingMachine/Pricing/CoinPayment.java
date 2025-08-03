package org.example.VendingMachine.Pricing;

public class CoinPayment implements PaymentMethods {

    @Override
    public int settlePayment(int amtToPay, int userMoney) {
        if (userMoney < amtToPay) {
            System.out.println("Insufficient funds. Please insert more coins.");
            return userMoney; // Return the remaining money if insufficient
        } else {
            int change = userMoney - amtToPay;
            System.out.println("Payment successful. Your change is: " + change + " cents.");
            return change;
        }
    }
}
