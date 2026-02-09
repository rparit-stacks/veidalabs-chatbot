package com.rps.veidalabs.controller;

import com.rps.veidalabs.dto.ApiResponse;
import com.rps.veidalabs.dto.ThreadResponse;
import com.rps.veidalabs.service.ThreadService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
public class ThreadController {

    private final ThreadService threadService;

    public ThreadController(ThreadService threadService) {
        this.threadService = threadService;
    }

    @GetMapping("/chats/{chatId}/threads")
    public ResponseEntity<ApiResponse<List<ThreadResponse>>> getChatThreads(@PathVariable Long chatId) {
        List<ThreadResponse> responses = threadService.getThreadsByChatId(chatId);
        return ResponseEntity.ok(ApiResponse.success("Threads retrieved successfully", responses));
    }

    @GetMapping("/threads/{id}")
    public ResponseEntity<ApiResponse<ThreadResponse>> getThread(@PathVariable Long id) {
        ThreadResponse response = threadService.getThreadById(id);
        return ResponseEntity.ok(ApiResponse.success("Thread retrieved successfully", response));
    }
}
