package org.lld.parkingLot.strategy.payment;

public class UPIPayment implements Payment {

    @Override
    public String name() {
        return "UPI";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Payed UPI-"+amount);
        return true;
    }
}
