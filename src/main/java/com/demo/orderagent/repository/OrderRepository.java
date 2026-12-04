package com.demo.orderagent.repository;

import com.demo.orderagent.model.Order;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Simple in-memory store. Data is lost when the app restarts.
 */
@Repository
public class OrderRepository {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    public Order save(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    public Collection<Order> findAll() {
        return orders.values();
    }

    public long count() {
        return orders.size();
    }
}
