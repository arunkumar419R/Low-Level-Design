package org.lld.parkingLot.core;

import lombok.Data;
import org.lld.parkingLot.types.VehicleType;

@Data
public class Vehicle {
    private final String numberPlate;
    private final VehicleType vehicleType;

    public Vehicle(String numberPlate, VehicleType vehicleType) {
        this.numberPlate = numberPlate;
        this.vehicleType = vehicleType;
    }
}
