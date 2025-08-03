package org.example.AirlineManagementSystem.Booking;

import org.example.AirlineManagementSystem.Flight.Flight;
import org.example.AirlineManagementSystem.Flight.Seat;
import org.example.AirlineManagementSystem.Passenger;

import java.util.Map;

public class BookingManager {
    private static BookingManager instance;
    private final Map<String, Booking> bookings;

    private BookingManager() {
        bookings = new java.util.HashMap<>();
    }

    public static BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public synchronized  Booking createBooking(Flight flight, Passenger passenger, Seat seat, double price) {
        Booking booking = new Booking(flight, passenger, seat, price);
        bookings.put(booking.getId(), booking);
        return booking;
    }

    public synchronized void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            booking.cancel();
            bookings.remove(bookingId);
        }
    }
}
