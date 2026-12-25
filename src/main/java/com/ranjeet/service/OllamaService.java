
package com.ranjeet.service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.Objects;

@Service
public class OllamaService {

    private final ChatClient chatClient;

    public OllamaService(ChatClient.Builder builder, ChatMemory chatMemory) {
            this.chatClient = builder
                    .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                    .defaultOptions(OllamaChatOptions.builder()
                            .numPredict(200)
                            .build())
                    .build();

    }

    public String ask(String message) {

        return Objects.requireNonNull(chatClient.prompt()
                        .system("i'm expert for test example")
                        .user(message)
                        .call()
                        .chatResponse())
                .getResult()
                .getOutput()
                .getText();
    }

    public Flux<String> askStream(String message) {
        return this.chatClient
                .prompt()
                .system("i'm expert for test example")
                .user(message)
                .stream()
                .content();
    }

   /* @PostConstruct
    public String promptTemplateExample(){
        System.out.println("ghjkhghjkhghjghjhghjghj");
        var template = PromptTemplate.builder().template("what is {techName} with some example").build();
        var ans = chatClient.prompt(new Prompt(template.render(Map.of(
                "techName","Java"
        )))).call().content();
        System.out.println(ans);
        return ans;
    }*/

}
