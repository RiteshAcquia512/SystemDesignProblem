package org.example.CarRentalSystem.Vehicle;

public class Honda extends Vehicle {

    public Honda(String model, String licensePlateNumber, double rentalPrice) {
        super("Honda", model, licensePlateNumber, rentalPrice);
    }

    @Override
    public String toString() {
        return "Honda{" +
                "model='" + getModel() + '\'' +
                ", licensePlateNumber='" + getLicensePlateNumber() + '\'' +
                ", rentalPrice=" + getRentalPrice() +
                '}';
    }
}
