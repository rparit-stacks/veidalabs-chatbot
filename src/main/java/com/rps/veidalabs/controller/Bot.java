package com.rps.veidalabs.controller;

import com.rps.veidalabs.dto.ApiResponse;
import com.rps.veidalabs.dto.ThreadRequest;
import com.rps.veidalabs.dto.ThreadResponse;
import com.rps.veidalabs.service.ThreadService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/bot")
public class Bot {

    private final ThreadService threadService;

    public Bot(ThreadService threadService) {
        this.threadService = threadService;
    }

    @PostMapping("/chats/{chatId}/ask")
    public ResponseEntity<ApiResponse<ThreadResponse>> askQuestion(
            @PathVariable Long chatId,
            @Valid @RequestBody ThreadRequest request
    ) {
        ThreadResponse response = threadService.createThread(chatId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Question answered successfully", response));
    }
}
