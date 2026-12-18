package org.lld.parkingLot.strategy.fare;

import org.lld.parkingLot.core.Ticket;
import org.lld.parkingLot.types.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class HourlyFare implements FareStrategy{
    private final Map<VehicleType, Double> ratePerHour = Map.of(
            VehicleType.BIKE,  10.0,
            VehicleType.CAR,   30.0,
            VehicleType.TRUCK, 60.0);

    @Override
    public double getFare(Ticket ticket) {
        long minutes = Duration.between(ticket.getEntryTime(), LocalDateTime.now().plusHours(2)).toMinutes();
        long hours = Math.max(1, (long) Math.ceil(minutes / 60.0));  // round up, minimum 1 hour
        double fare =  hours * ratePerHour.get(ticket.getVehicle().getVehicleType());
        System.out.println("Hourly fare- "+ ticket.getVehicle().getVehicleType() +":"+ fare);
        return fare;
    }
}
