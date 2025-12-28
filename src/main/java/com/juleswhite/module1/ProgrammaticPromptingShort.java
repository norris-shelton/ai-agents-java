package com.juleswhite.module1;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.openai.models.chat.completions.ChatCompletionSystemMessageParam;
import com.openai.models.chat.completions.ChatCompletionUserMessageParam;

/**
 * Use ChatGPT to generate a Java function that swaps the keys and values in a dictionary.
 * @author norris.shelton
 */
public class ProgrammaticPromptingShort {

    public static void main(String[] args) {
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();
        ChatCompletionCreateParams.Builder paramsBuilder =
            ChatCompletionCreateParams.builder().model(ChatModel.GPT_4_1).maxCompletionTokens(1000);
        paramsBuilder.addMessage(
            ChatCompletionSystemMessageParam.builder()
                                            .content("You are an expert software engineer that writes clean Java code. You always document your code.")
                                            .build());
        paramsBuilder.addMessage(
            ChatCompletionUserMessageParam.builder()
                                          .content("Please implement a function to swap the keys and values in a dictionary.")
                                          .build());

        ChatCompletion completion = client.chat().completions().create(paramsBuilder.build());
        String response = completion.choices().getFirst().message().content().get();
        System.out.println(response);
    }
}
