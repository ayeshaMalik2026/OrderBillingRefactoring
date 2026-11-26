
package com.uet.legacy;

public class CashOnDeliveryPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {

        if (amount > 25000) {
            System.out.println(
                    "Cash on delivery not allowed above PKR 25,000."
            );
            return false;
        }

        System.out.println(
                "Cash on Delivery payment is pending. Amount: PKR " + amount
        );

        return true;
    }
}

