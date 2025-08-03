package org.example.Creational.FactoryPattern;

public class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "bus":
                return new Bus();
            case "train":
                return new Train();
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}
