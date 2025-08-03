package org.example.Practice.CarRentalPractice;

import org.example.Practice.CarRentalPractice.PaymentStrategy.CreditCard;
import org.example.Practice.CarRentalPractice.PaymentStrategy.Payment;
import org.example.Practice.CarRentalPractice.VehicleFactory.Vehicle;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CarRentalDemo {
    public static void main(String[] args) {
        // Create an instance of the CarRentalSys
        CarRentalSys carRentalSys = CarRentalSys.getInstance();

        // Create a user
        User ritesh = carRentalSys.createUser("Ritesh", "ritesh123@gmail.com", "1234567890", "DL123456");
        User atharva = carRentalSys.createUser("Atharav", "atharva123@gmail.com", "12345672390", "DL123444");

        // Create vehicles
        Vehicle toyota = carRentalSys.createVehicle("Toyota", "Camry", "ABC123", 2020, 100);
        Vehicle honda = carRentalSys.createVehicle("Honda", "Civic", "XYZ456", 2019, 80);
        Vehicle bmw = carRentalSys.createVehicle("BMW", "X5", "LMN789", 2021, 150);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Car Rental System!");
        System.out.println("Please select an option:");
        System.out.println("1. Rent a Vehicle");
        System.out.println("2. Exit");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Select a vehicle to rent:");
                System.out.println("1. Toyota Camry");
                System.out.println("2. Honda Civic");
                System.out.println("3. BMW X5");
                int vehicleChoice = scanner.nextInt();

                Vehicle selectedVehicle;
                switch (vehicleChoice) {
                    case 1:
                        selectedVehicle = toyota;
                        break;
                    case 2:
                        selectedVehicle = honda;
                        break;
                    case 3:
                        selectedVehicle = bmw;
                        break;
                    default:
                        System.out.println("Invalid vehicle choice.");
                        return;
                }

                System.out.println("Enter start date (YYYY-MM-DD):");
                String startDateInput = scanner.next();
                System.out.println("Enter end date (YYYY-MM-DD):");
                String endDateInput = scanner.next();

                // Assuming valid date parsing and payment method
                Payment paymentMethod = new Payment(new CreditCard()); // Placeholder for actual payment method

                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                try {
                    Date startDate = dateFormat.parse(startDateInput);
                    Date endDate = dateFormat.parse(endDateInput);

                    Reservation reservation = carRentalSys.createReservation(selectedVehicle, ritesh, startDate, endDate, paymentMethod);
                    System.out.println("Reservation created successfully: " + reservation);
                } catch (Exception e) {
                    System.out.println("Error creating reservation: " + e.getMessage());
                }
                break;
            case 2:
                System.out.println("Exiting the system. Thank you!");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }

    }
}
