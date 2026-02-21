package com.example.kafka.service;

import com.example.kafka.dto.EmailEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class EmailConsumer {

    private final JavaMailSender mailSender;
    private final ObjectMapper objectMapper;

    public EmailConsumer(JavaMailSender mailSender, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.mailSender = mailSender;
    }

    @KafkaListener(topics = "${app.kafka.topics.topic3}", groupId = "group_id")
    public void consume(String payload) {

        EmailEvent event = objectMapper.readValue(payload, EmailEvent.class);

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("noreply@test.com");
        message.setTo(event.getTo());
        message.setSubject(event.getSubject());
        message.setText(event.getBody());

        mailSender.send(message);
    }
}
