package org.example.AirlineManagementSystem.Flight;

public class Airline {
    private String modelNo;
    private String airlineName;
    private int totalSeats;

    public Airline(String modelNo, String airlineName, int totalSeats) {
        this.modelNo = modelNo;
        this.airlineName = airlineName;
        this.totalSeats = totalSeats;
    }

    public String getModelNo() {
        return modelNo;
    }

    public void setModelNo(String modelNo) {
        this.modelNo = modelNo;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
}
