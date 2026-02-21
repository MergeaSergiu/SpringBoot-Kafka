package com.example.kafka.controller;

import com.example.kafka.dto.EmailEvent;

import com.example.kafka.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class KafkaController {

    private final KafkaProducerService kafkaProducerService;

    public KafkaController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @GetMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestParam String message) {
        //kafkaProducerService.sendMessage(message);
        kafkaProducerService.send(message);
        return ResponseEntity.ok("Message sent successfully");
    }

    @PostMapping("/send-email")
    public ResponseEntity<String> sendEmail(@RequestBody EmailEvent emailEvent) {
        kafkaProducerService.sendEmailEvent(emailEvent);
        return ResponseEntity.ok("Email sent successfully");
    }

}
