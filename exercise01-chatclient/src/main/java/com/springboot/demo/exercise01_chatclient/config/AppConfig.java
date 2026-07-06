package com.springboot.demo.exercise01_chatclient.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
  @Bean
  ChatClient chatClient(ChatClient.Builder builder) {
    return builder //
        .defaultSystem(
            "You are a helpful assistant. Be concise and clear in your response.")
        .build();
  }
}