package com.rps.veidalabs.service;

import org.springframework.stereotype.Service;

@Service
public class BotService {

    public String generateAnswer(String question) {
        return "This is a sample answer for your question.";
    }
}
