package org.example.AirlineManagementSystem.Flight;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class FlightSearch {
    private final List<Flight> flights;

    public FlightSearch() {
        this.flights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public List<Flight> searchFlights(String origin, String destination, LocalDate departureTime) {
        return flights.stream()
                .filter(flight -> flight.getOrigin().equalsIgnoreCase(origin) &&
                                  flight.getDestination().equalsIgnoreCase(destination) &&
                        flight.getDepartureTime().toLocalDate().equals(departureTime))
                .collect(Collectors.toList());
    }
}
