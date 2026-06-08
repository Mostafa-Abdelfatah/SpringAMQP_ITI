package com.example.consumer.controller;

import com.example.consumer.model.Message;
import com.example.consumer.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/consumer")
@RestController
public class ConsumerController {
    public final ConsumerService service;

    // inject auto by context I can not put @Autowire
    @Autowired
    public ConsumerController(ConsumerService service){
        this.service = service;
    }

    @GetMapping("/messages")
    public List<Message> getMessages(){
        return service.getMessages();
    }

}
