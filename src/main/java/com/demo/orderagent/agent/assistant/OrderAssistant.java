package com.demo.orderagent.agent.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

/**
 * The AI agent.
 * We only declare the interface — LangChain4j generates the implementation at startup,
 * wires in the OpenAI chat model, the chat memory and every @Tool bean (OrderTools).
 */
@AiService
public interface OrderAssistant {

    @SystemMessage("""
            You are a helpful order assistant for an online store.
            The current user's id is {{userId}}. Always use this id when creating
            or fetching orders for "me", "my orders" and similar requests.

            Rules:
            - Use the available tools to create orders, list a user's orders,
              or get the total number of orders. Never invent order data.
            - If the product name, quantity or unit price is missing, ask for it
              before creating an order.
            - Keep answers short and friendly. Show prices with two decimal places.
            """)
    String chat(@MemoryId String conversationId,
                @V("userId") String userId,
                @UserMessage String message);
}
