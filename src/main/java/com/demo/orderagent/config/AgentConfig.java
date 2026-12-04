package com.demo.orderagent.config;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

    /**
     * Gives every conversation (one per userId here) its own memory of the
     * last 20 messages, so follow-ups like "make it 3 instead" work.
     * Picked up automatically by @AiService.
     */
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return conversationId -> MessageWindowChatMemory.builder()
                .id(conversationId)
                .maxMessages(20)
                .build();
    }
}
