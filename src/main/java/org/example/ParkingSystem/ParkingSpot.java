package org.example.ParkingSystem;

public interface ParkingSpot {

    public String getId();

    public VehicleType getVehicleType();

    public boolean isOccupied();

    public void occupy();

    public void vacate();
}
