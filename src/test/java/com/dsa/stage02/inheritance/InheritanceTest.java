package com.dsa.stage02.inheritance;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InheritanceTest {
    @Test
    void singleInheritanceCarReusesVehicle() {
        Car car = new Car("Toyota");
        assertTrue(car instanceof Vehicle);
        assertEquals("Toyota", car.getBrand());
        assertEquals("Car Toyota with 4 wheels", car.describe());
        assertEquals("Vehicle Toyota", new Vehicle("Toyota").describe());
    }

    @Test
    void multilevelInheritanceElectricCarExtendsCarExtendsVehicle() {
        ElectricCar electricCar = new ElectricCar("Tesla", 420);
        assertTrue(electricCar instanceof Car);
        assertTrue(electricCar instanceof Vehicle);
        assertEquals("Tesla", electricCar.getBrand());
        assertEquals(420, electricCar.getBatteryRangeKm());
        assertEquals("Car Tesla with 4 wheels and 420 km electric range", electricCar.describe());
        assertEquals("Tesla is charging", electricCar.charge());
    }

    @Test
    void hierarchicalInheritanceSharesAnimalParent() {
        Animal dog = new Dog("Rex");
        Animal cat = new Cat("Mia");
        assertEquals("Rex barks", dog.speak());
        assertEquals("Mia meows", cat.speak());
        assertEquals("Rex is eating", dog.eat());
        assertEquals("Mia is eating", cat.eat());
        assertEquals("Rex fetches the ball", ((Dog) dog).fetch());
        assertEquals("Mia scratches the post", ((Cat) cat).scratch());
    }

    @Test
    void hierarchicalInheritanceSharesEmployeeParent() {
        Employee employee = new Employee("Ana", 1000.0);
        Employee manager = new Manager("Bo", 1000.0, 250.0);
        Employee developer = new Developer("Cy", 900.0, "Java");
        assertEquals("Employee", employee.role());
        assertEquals(1000.0, employee.totalPay(), 1e-9);
        assertEquals("Manager", manager.role());
        assertEquals(1250.0, manager.totalPay(), 1e-9);
        assertEquals("Manager Bo earns 1250.0", manager.describe());
        assertEquals("Developer", developer.role());
        assertEquals(900.0, developer.totalPay(), 1e-9);
        assertEquals("Developer Cy earns 900.0 using Java", developer.describe());
    }

    @Test
    void baseAnimalBehavesCorrectly() {
        Animal animal = new Animal("Generic");
        assertEquals("Generic", animal.getName());
        assertEquals("Generic makes a sound", animal.speak());
        assertEquals("Generic is eating", animal.eat());
    }

    @Test
    void invalidConstructorValuesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Animal(null));
        assertThrows(IllegalArgumentException.class, () -> new Animal("  "));
        assertThrows(IllegalArgumentException.class, () -> new Dog(""));
        assertThrows(IllegalArgumentException.class, () -> new Vehicle(null));
        assertThrows(IllegalArgumentException.class, () -> new Car(" "));
        assertThrows(IllegalArgumentException.class, () -> new ElectricCar("Tesla", 0));
        assertThrows(IllegalArgumentException.class, () -> new ElectricCar("Tesla", -10));
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ana", -1));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ana", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Manager("Bo", 100, -5));
        assertThrows(IllegalArgumentException.class, () -> new Developer("Cy", 100, null));
        assertThrows(IllegalArgumentException.class, () -> new Developer("Cy", 100, "  "));
    }
}
