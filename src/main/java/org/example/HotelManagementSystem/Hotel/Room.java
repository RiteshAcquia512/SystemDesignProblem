package org.example.HotelManagementSystem.Hotel;

public class Room {
    private int roomNumber;
    private RoomType roomType;
    private boolean isAvailable;
    private double pricePerNight;

    public Room(int roomNumber, RoomType roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isAvailable = true;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void makeAvailable(boolean available) {
        isAvailable = available;
    }

    public void markAsBooked() {
        this.isAvailable = false;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber='" + roomNumber + '\'' +
                ", roomType=" + roomType +
                ", isAvailable=" + isAvailable +
                ", pricePerNight=" + pricePerNight +
                '}';
    }

    public int getId() {
        return roomNumber;
    }
}
