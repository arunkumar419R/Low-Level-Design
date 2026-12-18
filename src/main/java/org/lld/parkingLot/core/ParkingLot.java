package org.lld.parkingLot.core;

import org.lld.parkingLot.strategy.fare.FareStrategy;
import org.lld.parkingLot.strategy.payment.Payment;
import org.lld.parkingLot.strategy.spotAllocation.Allocation;
import org.lld.parkingLot.strategy.spotAllocation.SpotAllocationStrategy;

import java.util.*;

public class ParkingLot {
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final FareStrategy fareStrategy;
    private final SpotAllocationStrategy spotAllocationStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    public ParkingLot(FareStrategy fareStrategy, SpotAllocationStrategy spotAllocationStrategy) {
        this.fareStrategy = fareStrategy;
        this.spotAllocationStrategy = spotAllocationStrategy;
    }
    public void addParkingFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public Ticket park(Vehicle vehicle) throws Exception {
            Allocation allocation = spotAllocationStrategy.allocateSpot(floors, vehicle)
                    .orElseThrow(()->new IllegalArgumentException("Parking full for vehicle type"+vehicle.getVehicleType()));

                 ParkingSpot spot = allocation.spot();
                 spot.park(vehicle);
                 Ticket ticket = new Ticket(vehicle, allocation.floor().getFloorNumber(), spot);
                 activeTickets.put(ticket.getId(), ticket);
                 return ticket;
    }

    public double getFare(Ticket ticket) {
        return fareStrategy.getFare(ticket);
    }

    public void pay(double amount, Payment payment) {
        payment.pay(amount);
    }

    public void unpark(String ticketID) throws Exception {
        Ticket ticket = activeTickets.remove(ticketID);
        if(ticket == null) {
            throw new IllegalAccessException("Ticket not found - "+ticketID);
        }
        ticket.getParkingSpot().unpark();
    }
}
