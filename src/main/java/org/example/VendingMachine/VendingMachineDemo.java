package org.example.VendingMachine;

import org.example.VendingMachine.Pricing.CoinPayment;
import org.example.VendingMachine.Pricing.NotePayment;
import org.example.VendingMachine.Pricing.PaymentMethods;
import org.example.VendingMachine.Product.Product;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VendingMachineDemo {



    public static void main(String[] args) {
        VendingMachine vendingMachine = VendingMachine.getInstance();

        Product chips = vendingMachine.createProduct("chips", "1", "Lays", 10, 5);
        Product biscuit = vendingMachine.createProduct("biscuit", "2", "Oreo", 15, 10);
        Product drinks = vendingMachine.createProduct("drinks", "3", "Coke", 20, 8);
        Product chocolate = vendingMachine.createProduct("chocolate", "4", "Dairy Milk", 25, 12);

        vendingMachine.displayProducts();

        Scanner scanner = new Scanner(System.in);
        Map<Product, Integer> selectedProducts = new HashMap<>();

        while (true) {
            System.out.println("Enter the product ID you want to purchase (or -1 to finish):");
            int productId = scanner.nextInt();
            if (productId == -1) {
                break;
            }
            System.out.println("Enter the quantity you want to purchase:");
            int quantity = scanner.nextInt();
            Product selectedProduct = vendingMachine.getProductById(productId);
            selectedProducts.put(selectedProduct, selectedProducts.getOrDefault(selectedProduct, 0) + quantity);

            System.out.println("Selected Product: " + selectedProduct.getName() +
                    ", Price: " + selectedProduct.getPrice() +
                    ", Quantity: " + quantity);
        }

        System.out.println("Total Price: " + vendingMachine.calculateTotalPrice(selectedProducts));

        vendingMachine.displayPaymentMethods();
        System.out.println("Choose a payment method (1 for Coins, 2 for Notes):");
        int paymentMethodChoice = scanner.nextInt();
        PaymentMethods paymentMethod;

        if (paymentMethodChoice == 1) {
            paymentMethod = new CoinPayment();
        } else if (paymentMethodChoice == 2) {
            paymentMethod = new NotePayment();
        } else {
            System.out.println("Invalid payment method choice.");
            return;
        }

        System.out.println("Pay the amount");
        int amount = scanner.nextInt();
        vendingMachine.payAmount(amount, vendingMachine.calculateTotalPrice(selectedProducts), paymentMethod);
    }
}
