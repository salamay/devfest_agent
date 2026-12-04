package com.demo.orderagent.service;

import com.demo.orderagent.dto.CreateOrderRequest;
import com.demo.orderagent.model.Order;
import com.demo.orderagent.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/**
 * All order business logic lives here.
 * Both the REST controller and the AI agent's tools call this service,
 * so the agent never bypasses the same rules a normal API call follows.
 */
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {
        if (request.quantity() < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (request.unitPrice() == null || request.unitPrice().signum() < 0) {
            throw new IllegalArgumentException("Unit price must be zero or more");
        }

        BigDecimal total = request.unitPrice().multiply(BigDecimal.valueOf(request.quantity()));

        Order order = Order.builder()
                .id(UUID.randomUUID().toString())
                .userId(request.userId().trim())
                .productName(request.productName().trim())
                .quantity(request.quantity())
                .unitPrice(request.unitPrice())
                .totalAmount(total)
                .createdAt(LocalDateTime.now())
                .build();
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUser(String userId) {
        return orderRepository.findAll().stream()
                .filter(order -> order.getUserId().equalsIgnoreCase(userId.trim()))
                .sorted(Comparator.comparing(Order::getCreatedAt))
                .toList();
    }

    public long getTotalOrderCount() {
        return orderRepository.count();
    }
}
