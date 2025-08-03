package org.example.Basic;

public class DebitCard extends Card{
    public DebitCard(String name, String cardNumber) {
        super(name, cardNumber);
    }

    @Override
    public void pay() {
        System.out.println("DebitCard payment");
    }
}
