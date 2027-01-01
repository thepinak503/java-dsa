package com.dsa.stage02.packages.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PackageDemoMainTest {
    @Test
    void describeUsesCircleFromGeometryPackage() {
        String description = PackageDemoMain.describe(3.0);
        assertEquals("Radius 3.0, area " + Math.PI * 9.0 + ", circumference " + Math.PI * 6.0, description);
    }

    @Test
    void describeRejectsInvalidRadiusThroughCircle() {
        assertThrows(IllegalArgumentException.class, () -> PackageDemoMain.describe(0));
        assertThrows(IllegalArgumentException.class, () -> PackageDemoMain.describe(-2));
    }
}
