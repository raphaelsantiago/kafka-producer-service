package com.example.producer.controller;

import com.example.producer.dto.MessageRequest;
import com.example.producer.dto.MessageResponse;
import com.example.producer.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final KafkaProducerService producerService;

    public MessageController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(@RequestBody MessageRequest request) {
        String key = request.getKey() != null ? request.getKey() : UUID.randomUUID().toString();
        producerService.sendMessage(key, request.getMessage());
        return ResponseEntity.ok(new MessageResponse("accepted", "Message submitted to Kafka"));
    }
}

