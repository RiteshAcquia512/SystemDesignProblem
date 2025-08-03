package org.example.Basic;

import java.util.HashMap;

public class PaymentService {
    HashMap<String,PaymentMethod> paymentMethod;

    PaymentService(){
        paymentMethod = new HashMap<>();
    }

    public void addPaymentMethod(String name, PaymentMethod paymentMethod){
        this.paymentMethod.put(name, paymentMethod);
    }

    public void makePayment(String name){
        PaymentMethod paymentMethod = this.paymentMethod.get(name);
        if(paymentMethod == null){
            System.out.println("Payment method not found");
            return;
        }
        paymentMethod.pay();
    }
}
