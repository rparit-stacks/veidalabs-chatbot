package com.rps.veidalabs.dto;

public class ChatRequest {
    private String name;
    private Long userId;

    public ChatRequest() {
    }

    public ChatRequest(String name, Long userId) {
        this.name = name;
        this.userId = userId;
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
}
