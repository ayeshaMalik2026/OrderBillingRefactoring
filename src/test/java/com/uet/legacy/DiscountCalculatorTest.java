
package com.uet.legacy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator =
            new DiscountCalculator();

    @Test
    void testVIPDiscount() {
        List<Map<String, Object>> items = new ArrayList<>();

        double result = calculator.calculateDiscount(
                6000, "VIP", items);

        assertEquals(900, result, 0.01);
    }

    @Test
    void testStudentDiscount() {
        List<Map<String, Object>> items = new ArrayList<>();

        double result = calculator.calculateDiscount(
                5000, "STUDENT", items);

        assertEquals(400, result, 0.01);
    }

    @Test
    void testCorporateDiscount() {
        List<Map<String, Object>> items = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            items.add(new HashMap<>());
        }

        double result = calculator.calculateDiscount(
                10000, "CORPORATE", items);

        assertEquals(2000, result, 0.01);
    }

    @Test
    void testRegularDiscount() {
        List<Map<String, Object>> items = new ArrayList<>();

        double result = calculator.calculateDiscount(
                12000, "REGULAR", items);

        assertEquals(500, result, 0.01);
    }
}
