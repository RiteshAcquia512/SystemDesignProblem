package org.example.Practice;

import java.util.Scanner;

interface atm {
    void withdrawal(int a);
}

interface atm2 {
    void deposits(int a);
}

class bank implements atm, atm2 {


    @Override
    public void withdrawal(int a) {
        System.out.println("withdrawal amt is " + a);
    }

    @Override
    public void deposits(int a) {
        System.out.println("deposits amt is " + a);
    }
}

public class InterfaceExm {
    public static void main(String[] args) {
        bank obj = new bank();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount to withdraw:");
        int amountToWithdraw = sc.nextInt();
        System.out.println("Enter the amount to deposit:");
        int amountToDeposit = sc.nextInt();
        obj.withdrawal(amountToWithdraw); // This will call the method from bank class
        obj.deposits(amountToDeposit); // This will call the method from bank class
    }
}
