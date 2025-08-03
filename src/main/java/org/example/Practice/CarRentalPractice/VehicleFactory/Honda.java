package org.example.Practice.CarRentalPractice.VehicleFactory;

public class Honda extends Vehicle {

    public Honda(String model, String licensePlate, int year, int rentalPricePerDay) {
        super("Honda", model, licensePlate, year, rentalPricePerDay);
    }

    @Override
    public String toString() {
        return "Honda{" +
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
