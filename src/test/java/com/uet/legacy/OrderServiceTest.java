
package com.uet.legacy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class OrderServiceTest {

    private final OrderService service = new OrderService();

    private Map<String, Object> createOrder() {
        Map<String, Object> item = new HashMap<>();
        item.put("price", 1000.0);
        item.put("quantity", 1);

        Map<String, Object> order = new HashMap<>();
        order.put("customerEmail", "test@gmail.com");
        order.put("items", List.of(item));
        order.put("paymentMethod", "CASH_ON_DELIVERY");

        return order;
    }

    @Test
    void testEmptyOrder() {
        assertFalse(service.processOrder(new HashMap<>()));
    }

    @Test
    void testNullOrder() {
        assertFalse(service.processOrder(null));
    }

    @Test
    void testInvalidEmail() {
        Map<String, Object> order = createOrder();
        order.put("customerEmail", "invalidEmail");

        assertFalse(service.processOrder(order));
    }

    @Test
    void testEmptyItems() {
        Map<String, Object> order = createOrder();
        order.put("items", new ArrayList<>());

        assertFalse(service.processOrder(order));
    }

    @Test
    void testValidCashOnDelivery() {
        assertTrue(service.processOrder(createOrder()));
    }

    @Test
    void testCashOnDeliveryAboveLimit() {
        Map<String, Object> order = createOrder();

        Map<String, Object> item = new HashMap<>();
        item.put("price", 30000.0);
        item.put("quantity", 1);

        order.put("items", List.of(item));

        assertFalse(service.processOrder(order));
    }

    @Test
    void testValidCreditCard() {
        Map<String, Object> order = createOrder();
        order.put("paymentMethod", "CREDIT_CARD");
        order.put("cardNumber", "1234567812345678");

        assertTrue(service.processOrder(order));
    }

    @Test
    void testInvalidCreditCard() {
        Map<String, Object> order = createOrder();
        order.put("paymentMethod", "CREDIT_CARD");
        order.put("cardNumber", "12345");

        assertFalse(service.processOrder(order));
    }

    @Test
    void testValidEasyPaisa() {
        Map<String, Object> order = createOrder();
        order.put("paymentMethod", "EASYPAISA");
        order.put("mobileNumber", "03001234567");

        assertTrue(service.processOrder(order));
    }

    @Test
    void testInvalidEasyPaisa() {
        Map<String, Object> order = createOrder();
        order.put("paymentMethod", "EASYPAISA");
        order.put("mobileNumber", "12345");

        assertFalse(service.processOrder(order));
    }

    @Test
    void testUnsupportedPayment() {
        Map<String, Object> order = createOrder();
        order.put("paymentMethod", "UNKNOWN");

        assertFalse(service.processOrder(order));
    }
    
    @Test
    void testMissingPrice() {
        Map<String, Object> order = createOrder();

        Map<String, Object> item = new HashMap<>();
        item.put("quantity", 1);

        order.put("items", List.of(item));

        assertFalse(service.processOrder(order));
    }

    @Test
    void testMissingQuantity() {
        Map<String, Object> order = createOrder();

        Map<String, Object> item = new HashMap<>();
        item.put("price", 1000.0);

        order.put("items", List.of(item));

        assertFalse(service.processOrder(order));
    }

    @Test
    void testZeroPrice() {
        Map<String, Object> order = createOrder();

        Map<String, Object> item = new HashMap<>();
        item.put("price", 0.0);
        item.put("quantity", 1);

        order.put("items", List.of(item));

        assertFalse(service.processOrder(order));
    }

    @Test
    void testZeroQuantity() {
        Map<String, Object> order = createOrder();

        Map<String, Object> item = new HashMap<>();
        item.put("price", 1000.0);
        item.put("quantity", 0);

        order.put("items", List.of(item));

        assertFalse(service.processOrder(order));
    }

}
