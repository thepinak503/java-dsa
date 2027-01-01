package com.dsa.stage02.interfacesdemo;

public class UpiPayment implements Payment, Refundable {
    private final String upiId;

    public UpiPayment(String upiId) {
        if (upiId == null || upiId.isBlank()) {
            throw new IllegalArgumentException("UPI id must not be blank");
        }
        this.upiId = upiId;
    }

    public String getUpiId() {
        return upiId;
    }

    @Override
    public String pay(double amount) {
        validateAmount(amount);
        return "Paid " + amount + " via UPI " + upiId;
    }

    @Override
    public String providerName() {
        return "UPI";
    }

    private void validateAmount(double amount) {
        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Payment amount must be a positive finite number");
        }
    }
}
