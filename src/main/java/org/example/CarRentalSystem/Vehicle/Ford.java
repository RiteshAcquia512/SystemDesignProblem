package org.example.CarRentalSystem.Vehicle;

public class Ford extends Vehicle {

    public Ford(String model, String licensePlateNumber, double rentalPrice) {
        super("Ford", model, licensePlateNumber, rentalPrice);
    }

    @Override
    public String toString() {
        return "Ford{" +
                "model='" + getModel() + '\'' +
                ", licensePlateNumber='" + getLicensePlateNumber() + '\'' +
                ", rentalPrice=" + getRentalPrice() +
                '}';
    }
}
