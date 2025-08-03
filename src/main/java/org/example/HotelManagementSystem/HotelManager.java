package org.example.HotelManagementSystem;

import org.example.HotelManagementSystem.Hotel.Hotel;
import org.example.HotelManagementSystem.Hotel.Room;
import org.example.HotelManagementSystem.Hotel.RoomType;
import org.example.HotelManagementSystem.Payment.Payment;
import org.example.HotelManagementSystem.Payment.PaymentMode;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HotelManager {
    private static HotelManager instance;
    private Map<String, Hotel> hotels;
    private Map<String,Guest> guests;
    private Map<String, Booking> bookings;

    private HotelManager() {
        hotels = new HashMap<>();
        guests = new HashMap<>();
        bookings = new HashMap<>();
    }

    public static HotelManager getInstance() {
        if (instance == null) {
            instance = new HotelManager();
        }
        return instance;
    }

    public Room createRoom(String hotelId, int roomNumber, String roomType, double pricePerNight) {
        Hotel hotel = hotels.get(hotelId);
        if (hotel != null) {
            Room room = new Room(roomNumber, RoomType.valueOf(roomType.toUpperCase()), pricePerNight);
            hotel.addRoom(room);
            System.out.println("Room created: " + room.getRoomNumber() + " in hotel " + hotel.getName());
            return room;
        }
        return null;
    }

    public Hotel createHotel(String name, String address, String phoneNumber) {
        Hotel hotel = new Hotel(name, address, phoneNumber);
        hotels.put(hotel.getId(), hotel);
        System.out.println("Hotel created: " + hotel.getName());
        return hotel;
    }

    public void AvailableRooms(String hotelId) {
        Hotel hotel = hotels.get(hotelId);
        if (hotel != null) {
            long availableCount = hotel.getAvailableRooms();
            hotel.showRoom();
            System.out.println("Available rooms in " + hotel.getName() + ": " + availableCount);
        } else {
            System.out.println("Hotel not found.");
        }
    }

    public Guest createGuest(String name, String email, String phoneNumber) {
        Guest guest = new Guest(name, email, phoneNumber);
        guests.put(guest.getId(), guest);
        System.out.println("Guest added: " + guest.getName());
        return guest;
    }

    public boolean processPayment(String bookingId, PaymentMode paymentMode) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            paymentMode.processPayment(booking.getTotalPrice());
            System.out.println("Payment processed for booking: " + bookingId);
            return true;
        }
        System.out.println("Booking not found.");
        return false;
    }


    public Booking createBooking(String hotelId, int roomId, String guestId, Date checkInDate, PaymentMode paymentMode) {
        Hotel hotel = hotels.get(hotelId);
        Room room = hotel != null ? hotel.getRoomById(roomId) : null;
        Guest guest = guests.get(guestId);

        if (hotel != null && room != null && guest != null) {
            Booking booking = new Booking(hotelId, roomId, guestId, checkInDate, room.getPricePerNight(), paymentMode);
            bookings.put(booking.getBookingId(), booking);
            if (processPayment(booking.getBookingId(), paymentMode)) {
                hotel.bookRoom(room);
                room.markAsBooked();
            } else {
                System.out.println("Payment failed for booking: " + booking.getBookingId());
                return null;
            }
            System.out.println("Booking created: " + booking.getBookingId());

            return booking;
        }
        return null;
    }


    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            Hotel hotel = hotels.get(booking.getHotelId());
            Room room = hotel != null ? hotel.getRoomById(booking.getRoomId()) : null;
            if (room != null) {
                hotel.makeAvailableRooms(room.getRoomNumber());
                bookings.remove(bookingId);
                System.out.println("Booking cancelled: " + bookingId);
                System.out.println("Refund Amount  " + (booking.getTotalPrice()-100L) );
            } else {
                System.out.println("Room not found for cancellation.");
            }
        } else {
            System.out.println("Booking not found.");
        }
    }


    public void removeOutdated() {
        var iterator = bookings.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            Booking booking = entry.getValue();
            if (booking.getCheckOutDate().before(new Date())) {
                Hotel hotel = hotels.get(booking.getHotelId());
                hotel.makeAvailableRooms(booking.getRoomId());
                iterator.remove();
                System.out.println("Booking expired and removed: " + booking.getBookingId());
            }
        }
    }

    public void getAllBooking(String hotelId) {
        for (Booking booking : bookings.values()) {
            Hotel hotel = hotels.get(booking.getHotelId());
            if (hotel != null && hotel.getId().equals(hotelId)) {
                Room room = hotel.getRoomById(booking.getRoomId());
                System.out.println("Booking " + booking.getBookingId() + " for Hotel: " + room);
            }
        }
    }

}
