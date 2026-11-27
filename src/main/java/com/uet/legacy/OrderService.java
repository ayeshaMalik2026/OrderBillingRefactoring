
package com.uet.legacy;

import java.util.List;
import java.util.Map;

public class OrderService {

    private final DiscountCalculator discountCalculator;
    private final TaxCalculator taxCalculator;
    private final OrderRepository orderRepository;
    private final NotificationService emailNotification;
    private final NotificationService smsNotification;

    // Default constructor
    public OrderService() {
        this(
                new DiscountCalculator(),
                new TaxCalculator(),
                new FileOrderRepository(),
                new EmailNotification(),
                new SMSNotification()
        );
    }

    // Constructor injection
    public OrderService(
            DiscountCalculator discountCalculator,
            TaxCalculator taxCalculator,
            OrderRepository orderRepository,
            NotificationService emailNotification,
            NotificationService smsNotification) {

        this.discountCalculator = discountCalculator;
        this.taxCalculator = taxCalculator;
        this.orderRepository = orderRepository;
        this.emailNotification = emailNotification;
        this.smsNotification = smsNotification;
    }

    public boolean processOrder(Map<String, Object> orderData) {

        if (orderData == null || orderData.isEmpty()) {
            System.out.println("Error: Order data is empty!");
            return false;
        }

        String email = (String) orderData.get("customerEmail");

        if (email == null || !email.contains("@")) {
            System.out.println("Error: Invalid customer email!");
            return false;
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> items =
                (List<Map<String, Object>>) orderData.get("items");

        if (items == null || items.isEmpty()) {
            System.out.println("Error: Cart has no items!");
            return false;
        }

        double rawTotal = 0.0;

        for (Map<String, Object> item : items) {

            if (item == null
                    || !item.containsKey("price")
                    || !item.containsKey("quantity")) {

                System.out.println("Error: Missing item price or quantity!");
                return false;
            }

            double price = ((Number) item.get("price")).doubleValue();
            int quantity = ((Number) item.get("quantity")).intValue();

            if (price <= 0 || quantity <= 0) {
                System.out.println("Error: Invalid price or quantity!");
                return false;
            }

            rawTotal += price * quantity;
        }

        // Calculate discount
        String customerType =
                (String) orderData.getOrDefault("customerType", "REGULAR");

        double discount = discountCalculator.calculateDiscount(
                rawTotal, customerType, items);

        double netAmount = rawTotal - discount;

        // Calculate tax
        String country =
                (String) orderData.getOrDefault("country", "PK");

        double tax = taxCalculator.calculateTax(netAmount, country);

        double payableAmount = netAmount + tax;

        // Get payment method
        String paymentMethod =
                (String) orderData.getOrDefault("paymentMethod", "CASH");

        // Validate credit card
        if ("CREDIT_CARD".equals(paymentMethod)) {

            String cardNumber =
                    (String) orderData.getOrDefault("cardNumber", "");

            if (!cardNumber.matches("\\d{16}")) {
                System.out.println("Card declined: Must be 16 digits.");
                return false;
            }
        }

        // Validate EasyPaisa mobile number
        if ("EASYPAISA".equals(paymentMethod)) {

            String mobileNumber =
                    (String) orderData.getOrDefault("mobileNumber", "");

            if (!mobileNumber.matches("03\\d{9}")) {
                System.out.println("EasyPaisa failed: Invalid mobile number.");
                return false;
            }
        }

        // Select payment strategy using factory
        PaymentStrategyFactory factory =
                new PaymentStrategyFactory();

        PaymentStrategy paymentStrategy =
                factory.getPaymentStrategy(paymentMethod);

        if (paymentStrategy == null) {
            System.out.println("Error: Unsupported payment method!");
            return false;
        }

        // Process payment
        if (!paymentStrategy.pay(payableAmount)) {
            return false;
        }

        // Save order
        orderRepository.saveOrder(orderData);

        // Send notification
        String message = "Your order is confirmed! Payable amount: PKR "
                + String.format("%.2f", payableAmount);

        String notifyChannel =
                (String) orderData.getOrDefault("notifyChannel", "EMAIL");

        if ("EMAIL".equals(notifyChannel)) {
            emailNotification.sendNotification(message);

        } else if ("SMS".equals(notifyChannel)) {
            smsNotification.sendNotification(message);
        }

        return true;
    }
}
