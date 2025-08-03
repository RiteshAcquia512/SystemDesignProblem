package org.example.AirlineManagementSystem.Flight;

public enum SEATTYPE {
    ECONOMY,
    BUSINESS,
    FIRST_CLASS,
    PREMIUM_ECONOMY;

    public static String getSeatTypeName(SEATTYPE seatType) {
        switch (seatType) {
            case ECONOMY:
                return "Economy Class";
            case BUSINESS:
                return "Business Class";
            case FIRST_CLASS:
                return "First Class";
            case PREMIUM_ECONOMY:
                return "Premium Economy Class";
            default:
                return "Unknown Seat Type";
        }
    }
}
