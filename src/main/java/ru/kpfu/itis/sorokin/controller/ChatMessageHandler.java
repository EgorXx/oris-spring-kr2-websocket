package ru.kpfu.itis.sorokin.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import ru.kpfu.itis.sorokin.dto.ChatMessageDto;
import ru.kpfu.itis.sorokin.model.ChatMessage;
import ru.kpfu.itis.sorokin.model.User;
import ru.kpfu.itis.sorokin.repository.ChatMessageRepository;
import ru.kpfu.itis.sorokin.repository.UserRepository;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class ChatMessageHandler {

    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;

    public ChatMessageHandler(ChatMessageRepository chatMessageRepository, UserRepository userRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.userRepository = userRepository;
    }

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessageDto handleMessage(ChatMessageDto messageDto, Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ChatMessage message = new ChatMessage();
        message.setContent(messageDto.getContent());
        message.setSentAt(LocalDateTime.now());
        message.setAuthor(user);

        chatMessageRepository.save(message);

        return new ChatMessageDto(message.getId(), message.getContent(),
                user.getUsername(), message.getSentAt());
    }
}
