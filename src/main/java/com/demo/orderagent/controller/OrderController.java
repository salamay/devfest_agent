package com.demo.orderagent.controller;

import com.demo.orderagent.agent.assistant.OrderAssistant;
import com.demo.orderagent.dto.ChatRequest;
import com.demo.orderagent.dto.ChatResponse;
import com.demo.orderagent.dto.CreateOrderRequest;
import com.demo.orderagent.dto.OrderCountResponse;
import com.demo.orderagent.model.Order;
import com.demo.orderagent.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderAssistant orderAssistant;

    // ---------- Classic REST endpoints ----------

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable String userId) {
        return orderService.getOrdersByUser(userId);
    }

    @GetMapping("/count")
    public OrderCountResponse getTotalOrderCount() {
        return new OrderCountResponse(orderService.getTotalOrderCount());
    }

    // ---------- AI agent endpoint ----------

    @PostMapping("/agent/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String reply = orderAssistant.chat(request.userId(), request.userId(), request.message());
        return new ChatResponse(request.userId(), reply);
    }
}
