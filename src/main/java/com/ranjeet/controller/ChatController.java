package com.ranjeet.controller;

import com.ranjeet.service.OllamaService;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final OllamaService aiService;

    public ChatController(OllamaService aiService) {

        this.aiService = aiService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String message) {
        System.out.println("vbnnjkljhhkhhjkhjkhhk");
        return aiService.ask(message);
    }

    @GetMapping("/ask-stream")
    public ResponseEntity<Flux<String>> askInStream(@RequestParam String message){
        return ResponseEntity.ok(aiService.askStream(message));
    }
}