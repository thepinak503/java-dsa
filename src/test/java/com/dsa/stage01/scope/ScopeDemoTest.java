package com.dsa.stage01.scope;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScopeDemoTest {
    @Test
    void constructorIncrementsSharedStaticCounter() {
        int before = ScopeDemo.createdInstances();
        ScopeDemo first = new ScopeDemo(10);
        ScopeDemo second = new ScopeDemo(20);
        assertEquals(before + 2, ScopeDemo.createdInstances());
        assertEquals(10, first.value());
        assertEquals(20, second.value());
    }

    @Test
    void instanceFieldsAreIndependentPerObject() {
        ScopeDemo first = new ScopeDemo(1);
        ScopeDemo second = new ScopeDemo(2);
        assertEquals(1, first.incrementCounter());
        assertEquals(2, first.incrementCounter());
        assertEquals(1, second.incrementCounter());
        assertEquals(2, first.counter());
        assertEquals(1, second.counter());
    }

    @Test
    void parameterShadowingUsesThisToReachField() {
        ScopeDemo demo = new ScopeDemo(10);
        assertEquals(10, demo.shadowedByParameter(99));
        assertEquals(99, demo.value());
    }

    @Test
    void localVariablesAreUsedForIntermediateCalculation() {
        ScopeDemo demo = new ScopeDemo(7);
        assertEquals(13, demo.computeWithLocal(3));
        assertEquals(-3, demo.computeWithLocal(-5));
        assertEquals(7, demo.value());
    }

    @Test
    void loopVariableScopeKeepsTotalLocal() {
        ScopeDemo demo = new ScopeDemo(0);
        assertEquals(55, demo.blockScopeSum(10));
        assertEquals(0, demo.blockScopeSum(0));
        assertEquals(1, demo.blockScopeSum(1));
        assertEquals(0, demo.value());
    }

    @Test
    void blockScopeSumRejectsNegativeLimit() {
        ScopeDemo demo = new ScopeDemo(0);
        assertThrows(IllegalArgumentException.class, () -> demo.blockScopeSum(-1));
    }
}
