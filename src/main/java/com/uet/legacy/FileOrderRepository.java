package com.uet.legacy;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class FileOrderRepository implements OrderRepository {

    @Override
    public void saveOrder(Map<String, Object> orderData) {

        try (FileWriter writer = new FileWriter("orders.txt", true)) {

            writer.write(orderData.toString());
            writer.write(System.lineSeparator());

            System.out.println("Order saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }
}