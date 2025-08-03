package org.example.Creational.FactoryPattern;

public class TransportServiceDemo {
    public static void main(String[] args) {
        Vehicle vehicle1 = VehicleFactory.createVehicle("car");
        vehicle1.transport();

        Vehicle vehicle2 = VehicleFactory.createVehicle("bus");
        vehicle2.transport();

        Vehicle vehicle3 = VehicleFactory.createVehicle("train");
        vehicle3.transport();
    }
}
