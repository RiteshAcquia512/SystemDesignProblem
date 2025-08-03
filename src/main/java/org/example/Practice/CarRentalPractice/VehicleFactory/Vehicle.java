package org.example.Practice.CarRentalPractice.VehicleFactory;

import java.util.Date;
import java.util.UUID;

public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private String licensePlate;
    private int year;
    private int rentalPricePerDay;
    private boolean isAvailable;
    private Date lastRentedDate;

    public Vehicle(String brand, String model, String licensePlate, int year, int rentalPricePerDay) {
        this.vehicleId = UUID.randomUUID().toString();
        this.brand = brand;
        this.model = model;
        this.licensePlate = licensePlate;
        this.year = year;
        this.rentalPricePerDay = rentalPricePerDay;
        this.isAvailable = true; // Default to available
        this.lastRentedDate = null; // No rental history initially
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(int rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Date getLastRentedDate() {
        return lastRentedDate;
    }

    public void setLastRentedDate(Date lastRentedDate) {
        this.lastRentedDate = lastRentedDate;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId='" + vehicleId + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", year=" + year +
                ", rentalPricePerDay=" + rentalPricePerDay +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
