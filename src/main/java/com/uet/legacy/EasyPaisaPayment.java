
package com.uet.legacy;

public class EasyPaisaPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {

        System.out.println(
                "Processing EasyPaisa payment of PKR " + amount
        );

        return true;
    }
}

