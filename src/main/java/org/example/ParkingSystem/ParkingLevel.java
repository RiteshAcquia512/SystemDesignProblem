package org.example.ParkingSystem;

import java.util.ArrayList;
import java.util.List;

public class ParkingLevel {
    private String levelId;
    private int totalSpots;
    private int availableSpots;

    private List<ParkingSpot> parkingSpots;


    public ParkingLevel(String levelId, int totalSpots,VehicleType vehicleType) {
        this.levelId = levelId;
        this.totalSpots = totalSpots;
        this.availableSpots = totalSpots; // Initially all spots are available
        this.parkingSpots = new ArrayList<>(totalSpots);
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public String getLevelId() {
        return levelId;
    }

    public int getTotalSpots() {
        return totalSpots;
    }

    public int getAvailableSpots() {
        return availableSpots;
    }

    public void occupySpot() {
        if (availableSpots > 0) {
            availableSpots--;

        } else {
            throw new IllegalStateException("No available spots on this level.");
        }
    }

    public void vacateSpot() {
        if (availableSpots < totalSpots) {
            availableSpots++;
        } else {
            throw new IllegalStateException("All spots are already vacant on this level.");
        }
    }
}
