package org.example.Practice.CarRentalPractice.VehicleFactory;

public class Toyota extends Vehicle {

    public Toyota(String model, String licensePlate, int year, int rentalPricePerDay) {
        super("Toyota", model, licensePlate, year, rentalPricePerDay);
    }

    @Override
    public String toString() {
        return "Toyota{" +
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
