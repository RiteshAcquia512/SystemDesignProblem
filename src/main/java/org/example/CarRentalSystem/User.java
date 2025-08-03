package org.example.CarRentalSystem;

import java.util.UUID;

public class User {
//    name, email, num, licence
    private long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String drivingLicense;

    public User(String name, String email, String phoneNumber, String drivingLicense) {
        this.id = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE; // Generate a unique ID
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.drivingLicense = drivingLicense;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getDrivingLicense() {
        return drivingLicense;
    }
}
