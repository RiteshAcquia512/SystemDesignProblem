package org.example.VendingMachine.Product;

public class ProductFactory {
    public static Product createProduct(String type, String id, String name, int price, int quantity) {
        switch (type.toLowerCase()) {
            case "chips":
                return new Chips(id, name, price, quantity);
            case "biscuit":
                return new Biscuit(id, name, price, quantity);
            case "drinks":
                return new Drinks(id, name, price, quantity);
            case "chocolate":
                return new Chocolate(id, name, price, quantity);
            default:
                throw new IllegalArgumentException("Unknown product type: " + type);
        }
    }
}
