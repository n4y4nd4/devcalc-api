package com.devcalc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void testAdd() {
        // assertEquals(10.0, service.add(10.0, 5.0), "10 + 5 deve ser 10 (PROPOSITADAMENTE FALHO)");
        assertEquals(15.0, service.add(10.0, 5.0), "10 + 5 deve ser 15");
    }

    @Test
    void testSubtract() {
        assertEquals(5.0, service.subtract(10.0, 5.0), "10 - 5 deve ser 5");
    }

    @Test
    void testMultiply() {
        assertEquals(50.0, service.multiply(10.0, 5.0), "10 * 5 deve ser 50");
    }

    @Test
    void testDivide() {
        assertEquals(2.0, service.divide(10.0, 5.0), "10 / 5 deve ser 2");
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.divide(10.0, 0.0);
        });
    }
}