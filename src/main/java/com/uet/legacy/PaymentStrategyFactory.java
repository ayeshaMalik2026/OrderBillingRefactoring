
package com.uet.legacy;

public class PaymentStrategyFactory {

    public PaymentStrategy getPaymentStrategy(String paymentMethod) {

        switch (paymentMethod) {

            case "CREDIT_CARD":
                return new CreditCardPayment();

            case "EASYPAISA":
                return new EasyPaisaPayment();

            case "CASH_ON_DELIVERY":
                return new CashOnDeliveryPayment();

            default:
                return null;
        }
    }
}
