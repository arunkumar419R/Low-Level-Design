package org.lld.parkingLot;

import org.lld.parkingLot.core.*;
import org.lld.parkingLot.strategy.fare.DialyFare;
import org.lld.parkingLot.strategy.fare.HourlyFare;
import org.lld.parkingLot.strategy.payment.UPIPayment;
import org.lld.parkingLot.strategy.spotAllocation.FirstFitStrategy;
import org.lld.parkingLot.types.VehicleType;

public class Test {
    public static void main(String[] args) throws Exception {
        System.out.println("Parking Lot started");
        ParkingSpot bikeSpot = new ParkingSpot(1,VehicleType.BIKE);
        ParkingSpot carSpot = new ParkingSpot(1,VehicleType.CAR);

        ParkingFloor floor0 = new ParkingFloor(0);
        ParkingFloor floor1 = new ParkingFloor(1);

        floor0.addParkingSpot(bikeSpot);
        floor0.addParkingSpot(carSpot);

        ParkingLot parkingLot = new ParkingLot(new HourlyFare(), new FirstFitStrategy());
        parkingLot.addParkingFloor(floor0);
        parkingLot.addParkingFloor(floor1);

        Vehicle bike = new Vehicle("1234", VehicleType.BIKE);
        Vehicle car = new Vehicle("5678", VehicleType.CAR);

        Ticket bikeTicket = parkingLot.park(bike);
        Ticket carTicket = parkingLot.park(car);
        double fare = parkingLot.getFare(bikeTicket);
        parkingLot.pay(fare, new UPIPayment());
        parkingLot.unpark(bikeTicket.getId());
    }
}
