package com.rps.veidalabs.service;

import com.rps.veidalabs.dto.ThreadRequest;
import com.rps.veidalabs.dto.ThreadResponse;
import com.rps.veidalabs.model.Chat;
import com.rps.veidalabs.model.Thread;
import com.rps.veidalabs.repository.ChatRepository;
import com.rps.veidalabs.repository.ThreadRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ThreadService {

    private final ThreadRepository threadRepository;
    private final ChatRepository chatRepository;
    private final BotService botService;

    public ThreadService(ThreadRepository threadRepository, ChatRepository chatRepository, BotService botService) {
        this.threadRepository = threadRepository;
        this.chatRepository = chatRepository;
        this.botService = botService;
    }

    public ThreadResponse createThread(Long chatId, ThreadRequest request) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("Chat not found with id: " + chatId));

        String answer = botService.generateAnswer(request.getQuestion());

        Thread thread = new Thread();
        thread.setName("Thread " + System.currentTimeMillis());
        thread.setQuestion(request.getQuestion());
        thread.setAnswer(answer);
        thread.setChat(chat);

        Thread savedThread = threadRepository.save(thread);
        return toResponse(savedThread);
    }

    public List<ThreadResponse> getThreadsByChatId(Long chatId) {
        List<Thread> threads = threadRepository.findByChatIdOrderByIdAsc(chatId);
        List<ThreadResponse> responses = new ArrayList<>();
        for (Thread thread : threads) {
            responses.add(toResponse(thread));
        }
        return responses;
    }

    public ThreadResponse getThreadById(Long id) {
        Thread thread = threadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Thread not found with id: " + id));
        return toResponse(thread);
    }

    private ThreadResponse toResponse(Thread thread) {
        List<com.rps.veidalabs.dto.ResourceResponse> resourceResponses = new ArrayList<>();
        if (thread.getResourcesList() != null && !thread.getResourcesList().isEmpty()) {
            for (com.rps.veidalabs.model.Resources resource : thread.getResourcesList()) {
                resourceResponses.add(new com.rps.veidalabs.dto.ResourceResponse(
                        resource.getId(),
                        resource.getTitle(),
                        resource.getUrl(),
                        resource.getType()
                ));
            }
        }

        return new ThreadResponse(
                thread.getId(),
                thread.getName(),
                thread.getQuestion(),
                thread.getAnswer(),
                resourceResponses
        );
    }
}
