package org.example.VendingMachine;

import org.example.VendingMachine.Pricing.PaymentMethods;
import org.example.VendingMachine.Product.Product;
import org.example.VendingMachine.Product.ProductFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VendingMachine {
    private static VendingMachine instance;
    private Map<Integer, Product> products;

    private VendingMachine(){
        products = new HashMap<>();
    }

    public static VendingMachine getInstance() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }

    public Product createProduct(String type, String id, String name, int price, int quantity) {

        Product product = ProductFactory.createProduct(type, id, name, price, quantity);
        if(product != null) {
            products.put(Integer.parseInt(id), product);
            return product;
        } else {
            throw new IllegalArgumentException("Product creation failed");
        }
    }

    public void addProductQuantity(Product product, int quantity) {
        if (product != null) {
            product.addQuantity(quantity);
        } else {
            throw new IllegalArgumentException("Product cannot be null");
        }
    }

    public void removeProductQuantity(Product product, int quantity) {
        if (product != null) {
            if (product.getQuantity() >= quantity) {
                product.setQuantity(product.getQuantity() - quantity);
            } else {
                throw new IllegalArgumentException("Not enough quantity available");
            }
        } else {
            throw new IllegalArgumentException("Product cannot be null");
        }
    }

    // In VendingMachine.java
    public int calculateTotalPrice(Map<Product, Integer> mp) {
        int price = 0;
        for (Map.Entry<Product, Integer> entry : mp.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            price += product.calPrice(quantity);
        }
        return price;
    }

    public void payAmount(int amount, int totalPrice, PaymentMethods paymentMethod) {
        if (amount < totalPrice) {
            throw new IllegalArgumentException("Insufficient amount provided");
        }
        int res =  paymentMethod.settlePayment(totalPrice, amount);
        System.out.println("Payment successful. Change returned: " + res);
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("Available Products:");
        for(Map.Entry<Integer,Product> entry : products.entrySet()){
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue().getName() +
                               ", Price: " + entry.getValue().getPrice() + ", Quantity: " + entry.getValue().getQuantity());

        }
    }

    public Product getProductById(int productId) {
        if (products.containsKey(productId)) {
            return products.get(productId);
        } else {
            throw new IllegalArgumentException("Product with ID " + productId + " does not exist.");
        }
    }

    public void displayPaymentMethods() {
        System.out.println("Available Payment Methods:");
        System.out.println("1. Via Coins");
        System.out.println("2. Via Notes");
    }
}
