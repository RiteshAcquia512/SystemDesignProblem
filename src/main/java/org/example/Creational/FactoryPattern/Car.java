package org.example.Creational.FactoryPattern;

public class Car implements Vehicle {
    @Override
    public void transport() {
        System.out.println("Transporting passengers by car.");
    }
}
