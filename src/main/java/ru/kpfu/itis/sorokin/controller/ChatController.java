package ru.kpfu.itis.sorokin.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import ru.kpfu.itis.sorokin.dto.ChatMessageDto;
import ru.kpfu.itis.sorokin.model.ChatMessage;
import ru.kpfu.itis.sorokin.model.User;
import ru.kpfu.itis.sorokin.repository.ChatMessageRepository;
import ru.kpfu.itis.sorokin.repository.UserRepository;
import ru.kpfu.itis.sorokin.service.CustomUserDetails;

import java.util.List;

@Controller
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;

    public ChatController(ChatMessageRepository chatMessageRepository, UserRepository userRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/chat")
    public String chat(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("messages", getLastMessages());
        return "chat";
    }

    @GetMapping("/chat/public")
    public String publicChat(Model model) {
        model.addAttribute("messages", getLastMessages());
        return "public_chat";
    }

    @GetMapping("/chat/my")
    public String myMessages(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<ChatMessageDto> messages = chatMessageRepository.findByAuthor(user).stream()
                .map(m -> new ChatMessageDto(m.getId(), m.getContent(),
                        user.getUsername(), m.getSentAt()))
                .toList();

        model.addAttribute("messages", messages);
        return "my_messages";
    }

    @PostMapping("/chat/{id}/delete")
    public String deleteMessage(@PathVariable Long id,
                                @AuthenticationPrincipal CustomUserDetails userDetails) {
        ChatMessage message = chatMessageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        if (!message.getAuthor().getId().equals(userDetails.getId())) {
            throw new RuntimeException("Cannot delete someone else's message");
        }

        chatMessageRepository.delete(message);
        return "redirect:/chat";
    }

    private List<ChatMessageDto> getLastMessages() {
        return chatMessageRepository.findTop50ByOrderBySentAtDesc().stream()
                .map(m -> new ChatMessageDto(m.getId(), m.getContent(),
                        m.getAuthor().getUsername(), m.getSentAt()))
                .toList();
    }
}
