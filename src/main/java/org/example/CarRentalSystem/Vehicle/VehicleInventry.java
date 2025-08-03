package org.example.CarRentalSystem.Vehicle;

import java.util.List;

public class VehicleInventry {
    private List<VehicleUtil> vehicleUtils;

    public VehicleInventry(List<VehicleUtil> vehicleUtils) {
        this.vehicleUtils = vehicleUtils;
    }

    public List<VehicleUtil> getVehicleUtils() {
        return vehicleUtils;
    }

    public void addVehicleUtil(VehicleUtil vehicleUtil) {
        vehicleUtils.add(vehicleUtil);
    }

}
