package org.example.HotelManagementSystem.Hotel;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Hotel {
    private String id;
    private String name;
    private String address;
    private String phoneNumber;
    private List<Room> rooms;
    private Long availableRooms;

    public Hotel(String name, String address, String phoneNumber) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.rooms = new ArrayList<>();
        this.availableRooms = 0L;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public Long getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Long availableRooms) {
        this.availableRooms = availableRooms;
    }

    public void addRoom(Room room) {
        if (rooms != null) {
            rooms.add(room);
            availableRooms++;
            System.out.println("Room " + room.getRoomNumber() + " added to hotel " + name + ".");
        }
    }

    public void makeAvailableRooms(int roomNo) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo) {
                room.makeAvailable(true);
                availableRooms++;
                System.out.println("Room " + roomNo + " is now available.");
                return;
            }
        }
    }

    public void bookRoom(Room room) {
        if (room != null && room.isAvailable()) {
            room.markAsBooked();
            availableRooms--;
            System.out.println("Room " + room.getRoomNumber() + " has been booked.");
        } else {
            System.out.println("Room " + room.getRoomNumber() + " is not available for booking.");
        }
    }

    public void showRoom(){
        System.out.println("Available rooms in " + rooms + ":");
        if (rooms != null && !rooms.isEmpty()) {
            System.out.println("Rooms in " + name + ":");
            for (Room room : rooms) {
                if (room.isAvailable()) {
                    System.out.println(room);
                }
            }
        } else {
            System.out.println("No rooms available in " + name + ".");
        }
    }

    public Room getRoomById(int roomId) {
        for (Room room : rooms) {
            if (room.getId() == roomId) {
                return room;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", rooms=" + rooms +
                ", availableRooms=" + availableRooms +
                '}';
    }
}
