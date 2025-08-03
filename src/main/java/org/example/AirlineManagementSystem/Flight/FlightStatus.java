package org.example.AirlineManagementSystem.Flight;

public enum FlightStatus {
    ON_TIME,
    DELAYED,
    CANCELLED,
    BOARDING,
    IN_FLIGHT,
    LANDED;

    public static String getFlightStatusName(FlightStatus status) {
        switch (status) {
            case ON_TIME:
                return "On Time";
            case DELAYED:
                return "Delayed";
            case CANCELLED:
                return "Cancelled";
            case BOARDING:
                return "Boarding";
            case IN_FLIGHT:
                return "In Flight";
            case LANDED:
                return "Landed";
            default:
                return "Unknown Status";
        }
    }
}
