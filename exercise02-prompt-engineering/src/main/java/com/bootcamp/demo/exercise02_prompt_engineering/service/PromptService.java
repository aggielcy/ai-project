package com.bootcamp.demo.exercise02_prompt_engineering.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PromptService {
  private final ChatClient chatClient;

  public PromptService(ChatClient.Builder builder){
    this.chatClient =builder.build();
  }
  
  public String reviewCode(String language, String code){
    String prompt = """
      You are a senior {language} developer.
      Review the following code and provide specific, actionable feedback:
      ```{language}
      {code}
      ```
    Focus on: correctness, readability, and potential bugs. 
    """;

    return chatClient.prompt(prompt)//
    .user(e-> e.text(prompt).param("language", language).param("code",code)) //
    .call() //block
    .content();
  }

}
