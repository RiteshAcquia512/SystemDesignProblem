package org.example.Basic;

abstract public class Card implements PaymentMethod {
    private String name;
    private String cardNumber;

    public Card(String name, String cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    public String getName() {
        return name;
    }

    public String getCardNumber() {
        return cardNumber;
    }
}
