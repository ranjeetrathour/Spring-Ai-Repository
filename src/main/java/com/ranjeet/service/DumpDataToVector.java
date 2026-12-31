package com.ranjeet.service;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DumpDataToVector {

    private final VectorStore vectorStore;

    @PostConstruct
    public void storeDocInVector() {

        List<String> texts = List.of(
                "Spring Boot is a Java framework used to build backend applications.",
                "Spring AI helps developers integrate AI models into Spring Boot applications.",
                "RAG stands for Retrieval Augmented Generation. It retrieves relevant information before sending a query to an LLM.",
                "Vector databases store numerical embeddings and support semantic similarity search.",
                "MariaDB is a relational database that also supports vector storage and similarity search."
        );

        List<Document> documents = texts.stream().map(Document::new)
                .toList();

        vectorStore.add(documents);
    }
}