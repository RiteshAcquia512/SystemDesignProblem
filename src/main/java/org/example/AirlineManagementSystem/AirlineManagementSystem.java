package org.example.AirlineManagementSystem;

import org.example.AirlineManagementSystem.Booking.Booking;
import org.example.AirlineManagementSystem.Booking.BookingManager;
import org.example.AirlineManagementSystem.Flight.Airline;
import org.example.AirlineManagementSystem.Flight.Flight;
import org.example.AirlineManagementSystem.Flight.FlightSearch;
import org.example.AirlineManagementSystem.Flight.Seat;
import org.example.AirlineManagementSystem.Payment.Payment;
import org.example.AirlineManagementSystem.Payment.PaymentProcessor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AirlineManagementSystem {
    private final Map<String, Flight> flights;
    private final Map<String, Airline> Airlines;
    private final Map<String, Passenger> passengers;
    private final FlightSearch flightSearch;
    private final BookingManager bookingManager;
    private final PaymentProcessor paymentProcessor;

    public AirlineManagementSystem() {
        flights = new HashMap<>();
        Airlines = new HashMap<>();
        passengers = new HashMap<>();
        flightSearch = new FlightSearch();
        bookingManager = BookingManager.getInstance();
        paymentProcessor = PaymentProcessor.getInstance();
    }

    public Passenger addPassenger(String name, String email) {
        Passenger passenger = new Passenger(name, email);
        passengers.put(passenger.getId(), passenger);
        return passenger;
    }

    public Airline addAirline(String tailNumber, String model, int totalSeats) {
        Airline Airline = new Airline(tailNumber, model, totalSeats);
        Airlines.put(tailNumber, Airline);
        return Airline;
    }

    public Flight addFlight(String source, String destination, LocalDateTime departure,
                            LocalDateTime arrival, String AirlineNumber) {
        Airline Airline = Airlines.get(AirlineNumber);
        Flight flight = new Flight(Airline, departure, arrival,source, destination);
        flights.put(flight.getFlightNumber(), flight);
        flightSearch.addFlight(flight);
        return flight;
    }

    public List<Flight> searchFlights(String source, String destination, LocalDate date) {
        return flightSearch.searchFlights(source, destination, date);
    }

    public Booking bookFlight(String flightNumber, String passengerId, Seat seat, double price) {
        Flight flight = flights.get(flightNumber);
        Passenger passenger = passengers.get(passengerId);
        return bookingManager.createBooking(flight, passenger, seat, price);
    }

    public void cancelBooking(String bookingNumber) {
        bookingManager.cancelBooking(bookingNumber);
    }

    public void processPayment(Payment payment) {
        paymentProcessor.processPayment(payment);
    }
}
