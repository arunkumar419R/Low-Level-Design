package org.lld.parkingLot.core;

import lombok.Data;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Data
public class ParkingFloor {
    @Getter
    private int floorNumber;
    private List<ParkingSpot> parkingSpotList = new ArrayList<>();

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void addParkingSpot(ParkingSpot parkingSpot) {
         parkingSpotList.add(parkingSpot);
    }

    public Optional<ParkingSpot> findParkingSpot(Vehicle vehicle){
        return parkingSpotList.stream().filter(s->s.canFit(vehicle)).findFirst();
    }

    public int freeSpotCount(){
        return (int)parkingSpotList.stream().filter(s->!s.isOccupied()).count();
    }


}
