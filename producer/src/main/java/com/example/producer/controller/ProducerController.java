package com.example.producer.controller;

import com.example.producer.config.ProducerConfig;
import com.example.producer.model.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/producer")
@RestController
public class ProducerController {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public ProducerController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/sendmsg")
    public ResponseEntity<Map<String, String>> sendMessage(@RequestBody Message msg) {

        rabbitTemplate.convertAndSend(ProducerConfig.EXCHANGE_NAME, ProducerConfig.ROUTING_KEY, msg);
        return ResponseEntity.ok(Map.of(
                "status",  "published",
                "message", "Message sent to RabbitMQ"
        ));
    }
}
