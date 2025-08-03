package org.example.CarRentalSystem.Vehicle;

public class VehicleFactory {

    public static Vehicle createVehicle(String company, String model, String registrationNumber, int perDayRate) {
        if (company == null || model == null || registrationNumber == null || perDayRate <= 0) {
            throw new IllegalArgumentException("Invalid vehicle parameters");
        }

        switch (company.toLowerCase()) {
            case "toyota":
                return new Toyota(model, registrationNumber, perDayRate);
            case "honda":
                return new Honda(model, registrationNumber, perDayRate);
            case "ford":
                return new Ford(model, registrationNumber, perDayRate);
            default:
                throw new IllegalArgumentException("Unknown vehicle company: " + company);
        }

    }
}
