package ru.kpfu.itis.sorokin.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.sorokin.dto.ChatMessageDto;
import ru.kpfu.itis.sorokin.model.ChatMessage;
import ru.kpfu.itis.sorokin.repository.ChatMessageRepository;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminChatController {

    private final ChatMessageRepository chatMessageRepository;

    public AdminChatController(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @GetMapping("/messages")
    public List<ChatMessageDto> getAllMessages() {
        return chatMessageRepository.findAll().stream()
                .map(m -> new ChatMessageDto(m.getId(), m.getContent(),
                        m.getAuthor().getUsername(), m.getSentAt()))
                .toList();
    }

    @DeleteMapping("/messages/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        ChatMessage message = chatMessageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        chatMessageRepository.delete(message);
        return ResponseEntity.ok().build();
    }
}
