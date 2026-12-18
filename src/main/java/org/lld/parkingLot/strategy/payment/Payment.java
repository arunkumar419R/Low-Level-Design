package org.lld.parkingLot.strategy.payment;

import org.lld.parkingLot.core.ParkingSpot;
import org.lld.parkingLot.core.Ticket;

public interface Payment {
    public String name();
    public boolean pay(double amount);
}
