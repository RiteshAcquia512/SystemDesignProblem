package org.example.CarRentalSystem.Vehicle;

public abstract class Vehicle {
//    companyName, model, year, license plate number,rentalPrice, isAvl
    private String companyName;
    private String model;
    private int year;
    private String licensePlateNumber;
    private double rentalPrice;
    private boolean isAvailable;

    public Vehicle(String companyName, String model, String licensePlateNumber, double rentalPrice) {
        this.companyName = companyName;
        this.model = model;
        this.year = 2025;
        this.licensePlateNumber = licensePlateNumber;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true; // Default to available
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getLicensePlateNumber() {
        return licensePlateNumber;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
