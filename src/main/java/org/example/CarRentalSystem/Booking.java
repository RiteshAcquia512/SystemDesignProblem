package org.example.CarRentalSystem;

import org.example.CarRentalSystem.Vehicle.Vehicle;

public class Booking {
//    bookingDate, updateDate, isCancel, bookingTill, User, Vehicle.
    private String bookingDate;
    private String updateDate;
    private boolean isCancelled;
    private String bookingTill;
    private User user;
    private Vehicle vehicle;

    public Booking(String bookingDate, String updateDate, boolean isCancelled, String bookingTill, User user, Vehicle vehicle) {
        this.bookingDate = bookingDate;
        this.updateDate = updateDate;
        this.isCancelled = isCancelled;
        this.bookingTill = bookingTill;
        this.user = user;
        this.vehicle = vehicle;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public String getBookingTill() {
        return bookingTill;
    }

    public User getUser() {
        return user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
