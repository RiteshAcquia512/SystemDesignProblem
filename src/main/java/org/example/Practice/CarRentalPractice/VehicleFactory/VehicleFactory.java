package org.example.Practice.CarRentalPractice.VehicleFactory;

public class VehicleFactory {

    public static Vehicle createVehicle(String brand, String model, String licensePlate, int year, int rentalPricePerDay) {
        switch (brand.toLowerCase()) {
            case "toyota":
                return new Toyota(model, licensePlate, year, rentalPricePerDay);
            case "honda":
                return new Honda(model, licensePlate, year, rentalPricePerDay);
            case "bmw":
                return new BMW(model, licensePlate, year, rentalPricePerDay);
            default:
                throw new IllegalArgumentException("Unknown vehicle brand: " + brand);
        }
    }
}
