
package com.uet.legacy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaxCalculatorTest {

    private final TaxCalculator calculator =
            new TaxCalculator();

    @Test
    void testPakistanTax() {
        double result = calculator.calculateTax(1000, "PK");
        assertEquals(170, result, 0.01);
    }

    @Test
    void testUSTax() {
        double result = calculator.calculateTax(1000, "US");
        assertEquals(80, result, 0.01);
    }

    @Test
    void testUKTax() {
        double result = calculator.calculateTax(1000, "UK");
        assertEquals(200, result, 0.01);
    }

    @Test
    void testDefaultTax() {
        double result = calculator.calculateTax(1000, "OTHER");
        assertEquals(150, result, 0.01);
    }
}
