package org.example.Practice.CarRentalPractice.VehicleFactory;

public class BMW extends Vehicle {

    public BMW(String model, String licensePlate, int year, int rentalPricePerDay) {
        super("BMW", model, licensePlate, year, rentalPricePerDay);
    }

    @Override
    public String toString() {
        return "BMW{" +
                "vehicleId='" + getVehicleId() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", licensePlate='" + getLicensePlate() + '\'' +
                ", year=" + getYear() +
                ", rentalPricePerDay=" + getRentalPricePerDay() +
                ", isAvailable=" + isAvailable() +
                '}';
    }
}
