package com.dsa.stage02.interfacesdemo;

public interface Refundable {
    default String refund(double amount) {
        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Refund amount must be a positive finite number");
        }
        return providerName() + " refunded " + amount;
    }

    String providerName();
}
