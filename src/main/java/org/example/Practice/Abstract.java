package org.example.Practice;

abstract class Ritesh {
    // Abstract method (does not have a body)
    abstract void display();

    // Regular method
    void show() {
        System.out.println("This is a regular method in an abstract class.");
    }
}

class Abdul extends Ritesh {
    // Implementing the abstract method
    @Override
    void display() {
        System.out.println("This is the implementation of the abstract method.");
    }
}

public class Abstract {
}
