package com.bootcamp.demo.exercise02_prompt_engineering.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.bootcamp.demo.exercise02_prompt_engineering.service.PromptService;

@Component
public class AppRunner implements CommandLineRunner{
  private final PromptService promptService;

  public AppRunner(PromptService promptService){
    this.promptService = promptService;
  }

  @Override 
  public void run(String...args){
    System.out.println("--- Code Review Template ---");
    String code = """
        public class Cat {
        private String name;
        public Cat(String name){
        this.name = name;}
        }
        """;
        System.out.println(promptService.reviewCode("Java", code));
  }

  
}
