package org.example.AirlineManagementSystem.Flight;

public class Seat {
    private final String seatNumber;
    private final SEATTYPE type;
    private SeatStatus status;

    public Seat(String seatNumber, SEATTYPE type) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.status = SeatStatus.AVAILABLE;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void reserve() {
        status = SeatStatus.RESERVED;
    }

    public void release() {
        status = SeatStatus.AVAILABLE;
    }

    public synchronized boolean isBooked() {
        return status == SeatStatus.OCCUPIED;
    }
}
