package com.rps.veidalabs.dto;

import jakarta.validation.constraints.NotBlank;

public class ThreadRequest {
    
    @NotBlank(message = "Question is required")
    private String question;

    public ThreadRequest() {
    }

    public ThreadRequest(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
