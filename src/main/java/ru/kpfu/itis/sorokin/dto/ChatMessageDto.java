package ru.kpfu.itis.sorokin.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatMessageDto {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DATE_TIME_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Long id;
    private String content;
    private String sender;
    private LocalDateTime sentAt;
    private String sentAtTime;
    private String sentAtDateTime;

    public ChatMessageDto() {
    }

    public ChatMessageDto(Long id, String content, String sender, LocalDateTime sentAt) {
        this.id = id;
        this.content = content;
        this.sender = sender;
        this.sentAt = sentAt;
        this.sentAtTime = sentAt != null ? sentAt.format(TIME_FMT) : "";
        this.sentAtDateTime = sentAt != null ? sentAt.format(DATE_TIME_FMT) : "";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
        this.sentAtTime = sentAt != null ? sentAt.format(TIME_FMT) : "";
        this.sentAtDateTime = sentAt != null ? sentAt.format(DATE_TIME_FMT) : "";
    }

    public String getSentAtTime() {
        return sentAtTime;
    }

    public String getSentAtDateTime() {
        return sentAtDateTime;
    }
}
