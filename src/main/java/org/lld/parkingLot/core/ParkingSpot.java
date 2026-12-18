package org.lld.parkingLot.core;

import lombok.Getter;
import org.lld.parkingLot.types.VehicleType;

public class ParkingSpot {
    private final int parkingSpotId;
    @Getter
    private VehicleType vehicleType;
    private Vehicle vehicle;

    public ParkingSpot(int parkingSpotId, VehicleType vehicleType) {
        this.parkingSpotId = parkingSpotId;
        this.vehicleType = vehicleType;
    }

    public synchronized void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        System.out.println("Parking Spot " + parkingSpotId + " " + vehicleType.name());
    }

    public synchronized void unpark() {
        this.vehicle = null;
        System.out.println("ParkingSpot vacated-" + parkingSpotId);
    }

    public boolean isOccupied() {
        return vehicle != null;
    }

    public boolean canFit(Vehicle vehicle){
        return !isOccupied() && vehicleType ==  vehicle.getVehicleType();
    }

}
