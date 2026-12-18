package org.lld.parkingLot.strategy.fare;

import org.lld.parkingLot.core.Ticket;

public interface FareStrategy {
    public double getFare(Ticket ticket);
}
