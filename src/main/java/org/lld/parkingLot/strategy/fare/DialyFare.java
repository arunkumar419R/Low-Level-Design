package org.lld.parkingLot.strategy.fare;

import org.lld.parkingLot.core.Ticket;

public class DialyFare implements FareStrategy{
    @Override
    public double getFare(Ticket ticket) {
        return 0;
    }
}
