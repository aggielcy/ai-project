package com.springboot.demo.exercise01_chatclient.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.springboot.demo.exercise01_chatclient.service.ChatService;

@Component
public class ChatRunner implements CommandLineRunner {
  private final ChatService chatService;

  public ChatRunner(ChatService chatService) {
    this.chatService = chatService;
  }

  @Override
  public void run(String... args) {
    System.out.println("--- Blocking Chat ---");
    String question = "What is the capital of Japan?";
    String answer = chatService.chat(question);
    System.out.println("Q:" + question);
    System.out.println("A:" + answer);

    question = "What is the highest usage of programming language in the world?";
    answer = chatService.chat(question);
    System.out.println("Q:" + question);
    System.out.println("A:" + answer);

    System.out.println("--- Stream Chat ---");
    question = "Write a story (more than 100 words) about robot.";
    chatService.streamChat(question) //
      .doOnNext(e -> System.out.println(e)) //
      .blockLast();

    System.out.println("--- Block Chat with Temperature ---");
    question = "What are the skills should be learned in order to become a developer?";

    System.out.println("Temperature 0.0 (deterministic)");
    System.out.println(chatService.chatWithTemperature(question, 0.0));

    System.out.println("Temperature 0.7 (balanced)");
    System.out.println(chatService.chatWithTemperature(question, 0.7));

    System.out.println("Temperature 1.5 (creative)");
    System.out.println(chatService.chatWithTemperature(question, 1.5));

  }
}