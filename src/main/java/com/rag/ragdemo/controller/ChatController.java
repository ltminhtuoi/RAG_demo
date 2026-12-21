package com.rag.ragdemo.controller;

import com.rag.ragdemo.dto.ChatRequest;
import com.rag.ragdemo.dto.ChatResponse;
import com.rag.ragdemo.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
class ChatController {
    private final ChatService chatService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request){
        return chatService.chat(request);
    }
}
