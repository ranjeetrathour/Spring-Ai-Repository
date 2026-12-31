
package com.ranjeet.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class OllamaService {

    private final ChatClient chatClient;
    @Value("classpath:prompts/systemprompts.st")
    private Resource systemPrompt;
    @Value("classpath:prompts/userprompts.st")
    private Resource userPrompt;

    private final VectorStore vectorStore;

    public OllamaService(ChatClient.Builder builder, ChatMemory chatMemory, VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.chatClient = builder
                    .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                    .defaultOptions(OllamaChatOptions.builder()
                            .numPredict(200)
                            .build())
                    .build();

    }

    public String ask(String message) {

        //get data from db
        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder()
                .topK(2).similarityThreshold(0.5).build());
        String collect = documents.stream().map(Document::getText).collect(Collectors.joining(", "));


        return Objects.requireNonNull(chatClient.prompt()
                        .system(system -> system
                                .text(this.systemPrompt)
                                .param("documents", collect))
                        .user(userQuery->userQuery.text(this.userPrompt).param("query",message))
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
