package com.uet.legacy;

import java.util.Map;

public interface OrderRepository {

    void saveOrder(Map<String, Object> orderData);
}