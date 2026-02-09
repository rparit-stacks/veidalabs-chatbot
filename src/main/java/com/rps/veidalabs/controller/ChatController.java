package com.rps.veidalabs.controller;

import com.rps.veidalabs.dto.ApiResponse;
import com.rps.veidalabs.dto.ChatRequest;
import com.rps.veidalabs.dto.ChatResponse;
import com.rps.veidalabs.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/user/{id}")
    public ResponseEntity<ApiResponse<List<ChatResponse>>> getChatOfUser(@PathVariable Long id){
        List<ChatResponse> chats = chatService.getChatOfUser(id);
        return ResponseEntity.ok(ApiResponse.success("Chats retrieved successfully", chats));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ChatResponse>> createChat(@RequestBody ChatRequest chatRequest) {
        ChatResponse chat = chatService.createChat(chatRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Chat created successfully", chat));
    }
}
