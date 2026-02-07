package com.example.DemoSpringAI.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/ai")
public class ChatController {

    private final RestClient restClient;

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    public ChatController(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @GetMapping("/chat")
    public Map<String, Object> chat(
            @RequestParam(defaultValue = "Tell me a random fact") String msg) {

    	Map<String, Object> body = Map.of(
    		    "model", "llama-3.1-8b-instant",
    		    "messages", List.of(
    		        Map.of("role", "user", "content", msg)
    		    )
    		);


        return restClient.post()
                .uri(apiUrl)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(Map.class);
    }
}
