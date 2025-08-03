package org.example.VendingMachine.Pricing;

public class NotePayment implements PaymentMethods{
    @Override
    public int settlePayment(int amtToPay, int userMoney) {
        if (userMoney < amtToPay) {
            System.out.println("Insufficient funds. Please insert more Notes.");
            return userMoney; // Return the remaining money if insufficient
        } else {
            int change = userMoney - amtToPay;
            System.out.println("Payment successful. Your change is: " + change + " notes.");
            return change;
        }
    }
}
