package com.demo.orderagent.agent.tools;

import com.demo.orderagent.dto.CreateOrderRequest;
import com.demo.orderagent.model.Order;
import com.demo.orderagent.service.OrderService;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Tools the AI agent can call.
 * The @Tool description tells the LLM WHEN to use each method,
 * and @P describes each argument so the LLM knows WHAT to pass.
 * Every tool delegates to OrderService — no business logic here.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderTools {

    private final OrderService orderService;

    @Tool("Creates a new order for a user. Use this when the user wants to place or create an order.")
    public Order createOrder(
            @P("The id of the user placing the order") String userId,
            @P("The name of the product being ordered") String productName,
            @P("How many units of the product, at least 1") int quantity,
            @P("The price of one unit of the product") double unitPrice) {

        log.info("[TOOL] createOrder(userId={}, product={}, qty={}, price={})",
                userId, productName, quantity, unitPrice);

        return orderService.createOrder(
                new CreateOrderRequest(userId, productName, quantity, BigDecimal.valueOf(unitPrice)));
    }

    @Tool("Returns all orders created by a specific user.")
    public List<Order> getOrdersByUser(@P("The id of the user whose orders to fetch") String userId) {
        log.info("[TOOL] getOrdersByUser(userId={})", userId);
        return orderService.getOrdersByUser(userId);
    }

    @Tool("Returns the total number of orders created in the system across all users.")
    public long getTotalOrderCount() {
        log.info("[TOOL] getTotalOrderCount()");
        return orderService.getTotalOrderCount();
    }
}
