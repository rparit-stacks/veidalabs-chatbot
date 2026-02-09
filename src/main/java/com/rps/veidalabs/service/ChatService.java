package com.rps.veidalabs.service;

import com.rps.veidalabs.dto.ChatRequest;
import com.rps.veidalabs.dto.ChatResponse;
import com.rps.veidalabs.dto.ResourceResponse;
import com.rps.veidalabs.dto.ThreadResponse;
import com.rps.veidalabs.model.Chat;
import com.rps.veidalabs.model.Resources;
import com.rps.veidalabs.model.Thread;
import com.rps.veidalabs.model.User;
import com.rps.veidalabs.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UserService userService;

    public List<ChatResponse> getChatOfUser(Long userId) {
        List<Chat> chats = chatRepository.findByUserIdOrderByIdDesc(userId);
        List<ChatResponse> chatResponses = new ArrayList<>();
        for (Chat chat : chats) {
            chatResponses.add(mapToChatResponse(chat));
        }
        return chatResponses;
    }

    public ChatResponse createChat(ChatRequest chatRequest) {
        User user = userService.getUserById(chatRequest.getUserId());

        Chat chat = new Chat();
        chat.setName(chatRequest.getName());
        chat.setUser(user);

        Chat savedChat = chatRepository.save(chat);
        return mapToChatResponse(savedChat);
    }

    private ChatResponse mapToChatResponse(Chat chat) {
        List<ThreadResponse> threadResponses = new ArrayList<>();
        if (chat.getThread() != null) {
            for (Thread thread : chat.getThread()) {
                threadResponses.add(mapToThreadResponse(thread));
            }
        }

        return new ChatResponse(
                chat.getId(),
                chat.getName(),
                chat.getUser().getId(),
                threadResponses
        );
    }

    private ThreadResponse mapToThreadResponse(Thread thread) {
        List<ResourceResponse> resourceResponses = new ArrayList<>();
        if (thread.getResourcesList() != null) {
            for (Resources resource : thread.getResourcesList()) {
                resourceResponses.add(mapToResourceResponse(resource));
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

    private ResourceResponse mapToResourceResponse(Resources resource) {
        return new ResourceResponse(
                resource.getId(),
                resource.getTitle(),
                resource.getUrl(),
                resource.getType()
        );
    }
}
