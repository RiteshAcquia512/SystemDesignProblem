package org.example.Practice;


class parent {

    void sum(int a, int b) {
        System.out.println("sum is " + (a + b));
    }

}

class child extends parent {

    void sum(int a, int b) {
        System.out.println("New sum method sum is " + (a + b));
    }


    void sum(int a, int b,int c) {
        System.out.println("New sum method sum is " + (a + b+c));
    }


}

public class Polymorphism {

    public static void main(String[] args) {
        child obj = new child(); // Upcasting
        obj.sum(10, 20); // This will call the overridden method in child class
    }


}
