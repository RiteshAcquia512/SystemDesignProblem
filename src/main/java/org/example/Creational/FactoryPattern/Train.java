package org.example.Creational.FactoryPattern;

public class Train implements Vehicle {
    @Override
    public void transport() {
        System.out.println("Transporting passengers by train.");
    }
}
