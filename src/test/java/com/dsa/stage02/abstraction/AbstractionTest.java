package com.dsa.stage02.abstraction;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AbstractionTest {
    @Test
    void washingMachineUsesSharedStartTemplate() {
        WashingMachine machine = new WashingMachine("LG");
        assertEquals("LG", machine.getBrand());
        assertEquals("washing clothes", machine.operate());
        assertEquals("LG: washing clothes", machine.start());
        assertEquals("LG washes for 30 minutes", machine.wash(30));
    }

    @Test
    void microwaveUsesSharedStartTemplate() {
        Microwave microwave = new Microwave("Samsung");
        assertEquals("heating food", microwave.operate());
        assertEquals("Samsung: heating food", microwave.start());
        assertEquals("Samsung heats food for 45 seconds", microwave.heat(45));
    }

    @Test
    void appliancesAreUsableThroughAbstractParentReference() {
        Appliance[] appliances = {new WashingMachine("Bosch"), new Microwave("Philips")};
        assertEquals("Bosch: washing clothes", appliances[0].start());
        assertEquals("Philips: heating food", appliances[1].start());
    }

    @Test
    void invalidBrandsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new WashingMachine(null));
        assertThrows(IllegalArgumentException.class, () -> new WashingMachine("  "));
        assertThrows(IllegalArgumentException.class, () -> new Microwave(""));
    }

    @Test
    void invalidDurationsAreRejected() {
        WashingMachine machine = new WashingMachine("LG");
        Microwave microwave = new Microwave("Samsung");
        assertThrows(IllegalArgumentException.class, () -> machine.wash(0));
        assertThrows(IllegalArgumentException.class, () -> machine.wash(-15));
        assertThrows(IllegalArgumentException.class, () -> microwave.heat(0));
        assertThrows(IllegalArgumentException.class, () -> microwave.heat(-5));
    }
}
