package org.example.Basic;

public class CreditCard extends Card{
    public CreditCard(String name, String cardNumber) {
        super(name, cardNumber);
    }

    @Override
    public void pay() {
        System.out.println("CreditCard payment");
    }
}
