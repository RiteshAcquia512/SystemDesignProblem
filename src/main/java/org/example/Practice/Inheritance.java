package org.example.Practice;

class GrandParent {
    public void sum(int a, int b) {
        System.out.println("mul is " + (a * b));
    }
}

class Parent2 {
    public void sum(int a, int b) {
        System.out.println("sub is " + (a - b));
    }
}

class Parent {
    public void sum(int a,int b) {
        System.out.println("sum is "+(a+b));
    }
}

class Child extends Parent {

}

public class Inheritance {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.sum(10, 20); // This will call the method from Parent class
    }
}
