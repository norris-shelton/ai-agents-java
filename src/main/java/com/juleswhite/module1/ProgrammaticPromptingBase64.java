package com.juleswhite.module1;

import java.util.ArrayList;
import java.util.List;

public class ProgrammaticPromptingBase64 {

    //
    // Set your API key as shown in the GitHub repository
    // export OPENAI_API_KEY="your-api-key"
    //
    public static void main(String[] args) {

        LLM llm = new LLM();

        // Create messages using the Message class
        List<Message> messages = new ArrayList<>();

        // Add system message
        messages.add(new Message("system",
                "You are an expert software engineer that prefers functional programming and can answer in only Base64."));

        // Add user message
        messages.add(new Message("user",
                "Write a function to swap the keys and values in a dictionary. Answer in natural language, English"));

        // Generate response using the LLM class
        String response = llm.generateResponse(messages);
        System.out.println(response);
    }
}