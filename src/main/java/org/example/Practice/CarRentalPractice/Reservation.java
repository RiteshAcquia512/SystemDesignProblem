package org.example.Practice.CarRentalPractice;


import org.example.Practice.CarRentalPractice.VehicleFactory.Vehicle;

import java.util.Date;
import java.util.UUID;

public class Reservation {
    private String revervationId;
    private Vehicle vehicle;
    private User user;
    private Date startDate;
    private Date endDate;
    private int totalPrice;
    private boolean isActive;

    public Reservation(Vehicle vehicle, User user, Date startDate, Date endDate, int totalPrice) {
        this.revervationId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.isActive = true; // Reservation is active by default
    }

    public String getRevervationId() {
        return revervationId;
    }

    public void setRevervationId(String revervationId) {
        this.revervationId = revervationId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void updateReservation(Date startDate, Date endDate, int totalPrice) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.vehicle.setLastRentedDate(endDate); // Update last rented date
    }

    public void cancelReservation() {
        this.isActive = false; // Mark the reservation as inactive
        this.vehicle.setAvailable(true); // Make the vehicle available again
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "revervationId='" + revervationId + '\'' +
                ", vehicle=" + vehicle +
                ", user=" + user +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalPrice=" + totalPrice +
                ", isActive=" + isActive +
                '}';
    }
}
