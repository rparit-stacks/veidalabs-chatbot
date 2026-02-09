package com.rps.veidalabs.dto;

import java.util.List;

public class ChatResponse {
    private Long id;
    private String name;
    private Long userId;
    private List<ThreadResponse> threads;

    public ChatResponse() {
    }

    public ChatResponse(Long id, String name, Long userId, List<ThreadResponse> threads) {
        this.id = id;
        this.name = name;
        this.userId = userId;
        this.threads = threads;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<ThreadResponse> getThreads() {
        return threads;
    }

    public void setThreads(List<ThreadResponse> threads) {
        this.threads = threads;
    }
}
