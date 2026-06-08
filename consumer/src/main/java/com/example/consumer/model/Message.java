package com.example.consumer.model;

import java.time.LocalDateTime;

public class Message {
    private String content;
    private String sender;
    private LocalDateTime receivedAt;

    public Message() {
    }

    public Message(String content, String sender, LocalDateTime receivedAt) {
        this.content = content;
        this.sender = sender;
        this.receivedAt = receivedAt;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String c) {
        this.content = c;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String s) {
        this.sender = s;
    }

    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(LocalDateTime t) {
        this.receivedAt = t;
    }
}
