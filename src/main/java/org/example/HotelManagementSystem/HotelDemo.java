package org.example.HotelManagementSystem;

import org.example.HotelManagementSystem.Hotel.Hotel;
import org.example.HotelManagementSystem.Hotel.Room;
import org.example.HotelManagementSystem.Payment.Cash;

import java.util.Date;

public class HotelDemo {
    public static void main(String[] args) {
        HotelManager hotelManager = HotelManager.getInstance();

        // Create a hotel
        Hotel hotel1 = hotelManager.createHotel("Grand Hotel", "1234 Main St", "555-123412");
        Hotel hotel2 = hotelManager.createHotel("OYO Hotel", "44123 Main St", "555-1234987");
        Hotel hotel3 = hotelManager.createHotel("OOYa Hotel", "5y7123 Main St", "555-123423456");

        Room room1 = hotelManager.createRoom(hotel1.getId(), 101, "DELUXE", 2500.0);
        Room room2 = hotelManager.createRoom(hotel1.getId(), 102, "STANDARD", 1500.0);
        Room room3 = hotelManager.createRoom(hotel2.getId(), 201, "SUITE", 3500.0);
        Room room4 = hotelManager.createRoom(hotel2.getId(), 202, "STANDARD", 1800.0);
        Room room5  = hotelManager.createRoom(hotel3.getId(), 301, "DELUXE", 3000.0);
        Room room6  = hotelManager.createRoom(hotel3.getId(), 302, "STANDARD", 2000.0);
        Room room7  = hotelManager.createRoom(hotel2.getId(), 401, "SUITE", 4000.0);
        Room room8  = hotelManager.createRoom(hotel2.getId(), 402, "STANDARD", 2200.0);

        Guest guest1 = hotelManager.createGuest("Ritesh P", "ritesh@gmail.com", "555-1234567");
        Guest guest2 = hotelManager.createGuest("Atharva", "atharva@gmail.com", "555-9876543");

        // Create bookings
        hotelManager.AvailableRooms(hotel2.getId());
        Booking booking1 = hotelManager.createBooking( hotel2.getId(), room4.getRoomNumber(),guest1.getId(), new Date(), new Cash());
        hotelManager.AvailableRooms(hotel2.getId());

    }
}
