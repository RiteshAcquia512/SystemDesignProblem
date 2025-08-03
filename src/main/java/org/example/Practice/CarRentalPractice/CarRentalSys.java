package org.example.Practice.CarRentalPractice;

import org.example.Practice.CarRentalPractice.PaymentStrategy.Payment;
import org.example.Practice.CarRentalPractice.VehicleFactory.Vehicle;
import org.example.Practice.CarRentalPractice.VehicleFactory.VehicleFactory;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class CarRentalSys {
    private static CarRentalSys instance;
    private Map<String,Vehicle> vehicleMap; // Map to store vehicles by their ID
    private Map<String,Reservation> reservations; // List to store reservations
    private Map<String, User> userMap; // Map to store users by their ID

    private CarRentalSys() {
        // Private constructor to prevent instantiation
        vehicleMap = new java.util.HashMap<>();
        reservations = new java.util.HashMap<>();
        userMap = new java.util.HashMap<>();
    }

    public static CarRentalSys getInstance() {
        if (instance == null) {
            instance = new CarRentalSys();
        }
        return instance;
    }

    public User createUser(String name, String email, String phoneNumber,String licenseNumber) {
        User user = new User(name, email, phoneNumber,licenseNumber);
        userMap.put(user.getUserId(), user); // Store user in the map
        return user;
    }

    public Vehicle createVehicle(String brand, String model, String licensePlate, int year, int rentalPricePerDay) {
        Vehicle vehicle = VehicleFactory.createVehicle(brand, model, licensePlate, year, rentalPricePerDay);
        vehicleMap.put(vehicle.getVehicleId(), vehicle); // Store vehicle in the map
        return vehicle;
    }

    public Reservation createReservation(Vehicle vehicle, User user, Date startDate, Date endDate, Payment paymentMethod) {
        if (!vehicle.isAvailable()) {
            throw new IllegalStateException("Vehicle is not available for rental: " + vehicle.getVehicleId());
        }
        int totalPrice = 0; // Initialize total price

        if (startDate.after(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date.");
        }

        if (startDate.before(new Date())) {
            throw new IllegalArgumentException("Start date cannot be in the past.");
        }

        try {
            totalPrice = payReservation(vehicle, user, startDate, endDate, paymentMethod); // Process payment
        }catch (IllegalStateException e) {
            throw new IllegalArgumentException("Invalid payment method or insufficient funds.");
        }

        Reservation reservation = new Reservation(vehicle, user, startDate, endDate, totalPrice);
        reservations.put(reservation.getRevervationId(), reservation); // Store reservation in the map
        vehicle.setAvailable(false); // Mark vehicle as not available
        vehicle.setLastRentedDate(endDate); // Update last rented date
        return reservation;
    }

    public List<Vehicle> getAvailableVehicles() {
        Date currentDate = new Date();

        return vehicleMap.values().stream()
                .peek(vehicle -> {
                    if (vehicle.getLastRentedDate() != null &&
                            vehicle.getLastRentedDate().before(currentDate) &&
                            !vehicle.isAvailable()) {
                        vehicle.setAvailable(true);
                    }
                })
                .filter(Vehicle::isAvailable)
                .toList();
    }

    public List<Reservation> getActiveReservations() {
        return reservations.values().stream()
                .filter(Reservation::isActive)
                .toList(); // Return a list of active reservations
    }

    public void cancelReservation(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null) {
            reservation.cancelReservation(); // Cancel the reservation
            System.out.println("Reservation cancelled successfully: " + reservationId);
            System.out.println("Your refund is : " + (reservation.getTotalPrice()>200 ? reservation.getTotalPrice()-200 : "No refund, less than 200"));
        } else {
            throw new IllegalArgumentException("Reservation not found: " + reservationId);
        }
    }

    public void updateReservation(String reservationId, Date startDate, Date endDate,Payment paymentMethod) {
        Reservation reservation = reservations.get(reservationId);
        int lastBookPrice = reservation.getTotalPrice();
        int totalPrice = 0; // Initialize total price

        try {
            totalPrice = reservation.getVehicle().getRentalPricePerDay() * ((int) ((endDate.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24)));
            if(totalPrice<lastBookPrice){
                System.out.println("No need to pay, Your extra refund is : "+ (lastBookPrice-totalPrice));
            }else{
                paymentMethod.processPayment(totalPrice-lastBookPrice);
            }
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException("Invalid payment method or insufficient funds.");
        }

        reservation.updateReservation(startDate, endDate, totalPrice); // Update the reservation
    }

    public int payReservation(Vehicle vehicle, User user, Date startDate, Date endDate, Payment paymentMethod) {
        if (vehicle.isAvailable()) {
            int totalPrice = vehicle.getRentalPricePerDay() * ((int) ((endDate.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24)));
            paymentMethod.processPayment(totalPrice);
            return totalPrice;
        } else {
            throw new IllegalStateException("Vehicle is not available for rental: " + vehicle.getVehicleId());
        }

    }


    public void showAllVehicles() {
        System.out.println("Available Vehicles:");
        for (Vehicle vehicle : getAvailableVehicles()) {
            System.out.println("ID: " + vehicle.getVehicleId() + ", Brand: " + vehicle.getBrand() + ", Model: " + vehicle.getModel() +
                    ", License Plate: " + vehicle.getLicensePlate() + ", Year: " + vehicle.getYear() +
                    ", Rental Price Per Day: " + vehicle.getRentalPricePerDay() + ", Available: " + vehicle.isAvailable());
        }
    }

}
