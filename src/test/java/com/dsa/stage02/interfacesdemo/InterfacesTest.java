package com.dsa.stage02.interfacesdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InterfacesTest {
    @Test
    void upiPaymentImplementsPaymentAndRefundable() {
        UpiPayment payment = new UpiPayment("alice@upi");
        assertTrue(payment instanceof Payment);
        assertTrue(payment instanceof Refundable);
        assertEquals("alice@upi", payment.getUpiId());
        assertEquals("UPI", payment.providerName());
        assertEquals("Paid 100.0 via UPI alice@upi", payment.pay(100.0));
        assertEquals("UPI refunded 40.0", payment.refund(40.0));
    }

    @Test
    void cardPaymentImplementsPayment() {
        CardPayment payment = new CardPayment("1234");
        assertTrue(payment instanceof Payment);
        assertEquals("1234", payment.getLastFourDigits());
        assertEquals("Card", payment.providerName());
        assertEquals("Paid 25.5 via card ending 1234", payment.pay(25.5));
    }

    @Test
    void paymentsArePolymorphicThroughInterfaceReference() {
        Payment[] payments = {new UpiPayment("bob@upi"), new CardPayment("9876")};
        assertEquals("UPI", payments[0].providerName());
        assertEquals("Card", payments[1].providerName());
        assertEquals("Paid 10.0 via UPI bob@upi", payments[0].pay(10.0));
        assertEquals("Paid 10.0 via card ending 9876", payments[1].pay(10.0));
    }

    @Test
    void invalidPaymentAmountsAreRejected() {
        Payment upi = new UpiPayment("alice@upi");
        Payment card = new CardPayment("1234");
        assertThrows(IllegalArgumentException.class, () -> upi.pay(0));
        assertThrows(IllegalArgumentException.class, () -> upi.pay(-1));
        assertThrows(IllegalArgumentException.class, () -> upi.pay(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> card.pay(0));
        assertThrows(IllegalArgumentException.class, () -> card.pay(-5));
        assertThrows(IllegalArgumentException.class, () -> card.pay(Double.POSITIVE_INFINITY));
    }

    @Test
    void defaultRefundValidatesAmount() {
        Refundable refundable = new UpiPayment("alice@upi");
        assertEquals("UPI refunded 5.0", refundable.refund(5.0));
        assertThrows(IllegalArgumentException.class, () -> refundable.refund(0));
        assertThrows(IllegalArgumentException.class, () -> refundable.refund(-2));
        assertThrows(IllegalArgumentException.class, () -> refundable.refund(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> refundable.refund(Double.POSITIVE_INFINITY));
    }

    @Test
    void invalidConstructorValuesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new UpiPayment(null));
        assertThrows(IllegalArgumentException.class, () -> new UpiPayment("  "));
        assertThrows(IllegalArgumentException.class, () -> new CardPayment(null));
        assertThrows(IllegalArgumentException.class, () -> new CardPayment("123"));
        assertThrows(IllegalArgumentException.class, () -> new CardPayment("12345"));
        assertThrows(IllegalArgumentException.class, () -> new CardPayment("12a4"));
        assertThrows(IllegalArgumentException.class, () -> new CardPayment("    "));
    }
}
