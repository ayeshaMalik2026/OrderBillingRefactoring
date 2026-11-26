
package com.uet.legacy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class OrderBillingEngineTest {

    private OrderBillingEngine engine = new OrderBillingEngine();

    @Test
    void testEmptyOrder() {
        Map<String, Object> order = new HashMap<>();
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testNullOrder() {
        assertFalse(engine.processOrder(null));
    }

    @Test
    void testInvalidEmail() {
        Map<String, Object> order = new HashMap<>();
        order.put("customerEmail", "invalidEmail");
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testEmptyItems() {
        Map<String, Object> order = new HashMap<>();
        order.put("customerEmail", "test@gmail.com");
        order.put("items", new ArrayList<>());
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testMissingItemPrice() {
        Map<String, Object> item = new HashMap<>();
        item.put("quantity", 2);

        Map<String, Object> order = createOrder(item);
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testZeroPrice() {
        Map<String, Object> item = createItem(0, 2);
        assertFalse(engine.processOrder(createOrder(item)));
    }

    @Test
    void testZeroQuantity() {
        Map<String, Object> item = createItem(100, 0);
        assertFalse(engine.processOrder(createOrder(item)));
    }

    @Test
    void testInvalidCreditCard() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "CREDIT_CARD");
        order.put("cardNumber", "12345");
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testInvalidEasyPaisaNumber() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "EASYPAISA");
        order.put("mobileNumber", "12345");
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testUnsupportedPaymentMethod() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "UNKNOWN");
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testCashOnDeliveryAboveLimit() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "CASH_ON_DELIVERY");
        order.put("items", List.of(createItem(30000, 1)));
        assertFalse(engine.processOrder(order));
    }

    @Test
    void testValidCreditCard() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "CREDIT_CARD");
        order.put("cardNumber", "1234567812345678");
        assertTrue(engine.processOrder(order));
    }

    @Test
    void testValidEasyPaisa() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "EASYPAISA");
        order.put("mobileNumber", "03001234567");
        assertTrue(engine.processOrder(order));
    }

    @Test
    void testValidCashOnDelivery() {
        Map<String, Object> order = createValidOrder();
        order.put("paymentMethod", "CASH_ON_DELIVERY");
        assertTrue(engine.processOrder(order));
    }

    private Map<String, Object> createValidOrder() {
        Map<String, Object> order = new HashMap<>();
        order.put("customerEmail", "test@gmail.com");
        order.put("items", List.of(createItem(1000, 1)));
        order.put("paymentMethod", "CASH_ON_DELIVERY");
        return order;
    }

    private Map<String, Object> createOrder(Map<String, Object> item) {
        Map<String, Object> order = new HashMap<>();
        order.put("customerEmail", "test@gmail.com");
        order.put("items", List.of(item));
        return order;
    }

    private Map<String, Object> createItem(double price, int quantity) {
        Map<String, Object> item = new HashMap<>();
        item.put("price", price);
        item.put("quantity", quantity);
        return item;
    }
}
