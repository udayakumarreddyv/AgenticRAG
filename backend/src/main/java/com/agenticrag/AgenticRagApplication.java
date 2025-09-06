package com.agenticrag;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main application class for the Agentic RAG Knowledge Assistant.
 * 
 * This application provides an AI-powered knowledge assistant that combines
 * RAG (Retrieval-Augmented Generation) with agentic reasoning to provide
 * intelligent document search and analysis capabilities.
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
public class AgenticRagApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgenticRagApplication.class, args);
    }
}
