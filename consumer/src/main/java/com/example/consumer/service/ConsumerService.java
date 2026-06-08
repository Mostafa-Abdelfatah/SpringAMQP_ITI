package com.example.consumer.service;

import com.example.consumer.config.ConsumerConfig;
import com.example.consumer.model.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ConsumerService {
    private final List<Message> messages = Collections.synchronizedList(new ArrayList<>());


    // the listener will work auto
    @RabbitListener(queues = ConsumerConfig.QUEUE_NAME)
    public void consumeMessage(Message msg){
        msg.setReceivedAt(LocalDateTime.now());
        messages.add(msg);
        System.out.printf("[Consumer] Received: sender=%s  content=%s%n",
                msg.getSender(), msg.getContent());
    }

    public List<Message> getMessages() {
        return List.copyOf(messages);
    }
}
