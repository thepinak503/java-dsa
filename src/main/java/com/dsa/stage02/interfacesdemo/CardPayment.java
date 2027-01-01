package com.dsa.stage02.interfacesdemo;

public class CardPayment implements Payment {
    private final String lastFourDigits;

    public CardPayment(String lastFourDigits) {
        if (lastFourDigits == null || !lastFourDigits.matches("\\d{4}")) {
            throw new IllegalArgumentException("Card suffix must be exactly four digits");
        }
        this.lastFourDigits = lastFourDigits;
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }

    @Override
    public String pay(double amount) {
        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Payment amount must be a positive finite number");
        }
        return "Paid " + amount + " via card ending " + lastFourDigits;
    }

    @Override
    public String providerName() {
        return "Card";
    }
}
