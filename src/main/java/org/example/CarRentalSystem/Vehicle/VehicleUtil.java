package org.example.CarRentalSystem.Vehicle;

public class VehicleUtil {
//    companyName, model, count
    private String companyName;
    private String model;
    private int count;

    public VehicleUtil(String companyName, String model, int count) {
        this.companyName = companyName;
        this.model = model;
        this.count = count;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getModel() {
        return model;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return "VehicleUtil{" +
                "companyName='" + companyName + '\'' +
                ", model='" + model + '\'' +
                ", count=" + count +
                '}';
    }
}
