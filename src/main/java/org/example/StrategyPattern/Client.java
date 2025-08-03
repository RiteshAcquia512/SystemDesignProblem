package org.example.StrategyPattern;

public class Client {
    public static void main(String[] args) {
        PaymentII paymentII = new PaymentII(new DebitCard());
        paymentII.pay();

        paymentII = new PaymentII(new CreditCard());
        paymentII.pay();
    }
}
