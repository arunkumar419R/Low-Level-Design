package org.lld.parkingLot.strategy.payment;

public class CardPayment implements Payment {
    @Override
    public String name() {
        return "CARD";
    }

    @Override
    public boolean pay(double amount) {
        return true;
    }
}
