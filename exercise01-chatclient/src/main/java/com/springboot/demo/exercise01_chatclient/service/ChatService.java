package com.springboot.demo.exercise01_chatclient.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {
  private final ChatClient chatClient;

  public ChatService(ChatClient chatClient) {
    this.chatClient = chatClient;
  }

  public String chat(String userMessage) {
    return chatClient.prompt() //
        .user(userMessage) //
        .call() //
        .content();
  }

  public Flux<String> streamChat(String userMessage) {
    return chatClient.prompt() //
        .user(userMessage) //
        .stream() //
        .content();
  }

  public String chatWithTemperature(String userMessage, double temperature) {
    return chatClient.prompt() //
        .user(userMessage) //
        .options(OllamaChatOptions.builder().temperature(temperature)) //
        .call() // stream()
        .content();
  }


}