package com.example.quizapp.springai_ollama.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ollama")
public class OllamaController {

    private ChatClient chatClient;

    public OllamaController(OllamaChatModel chatModel){
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){


        String reponse = chatClient
                .prompt(message)
                .call().content();

        return ResponseEntity.ok(reponse);

//        return  chatClient
//                .prompt(message)
//                .stream()
//                .content();
    }
}
