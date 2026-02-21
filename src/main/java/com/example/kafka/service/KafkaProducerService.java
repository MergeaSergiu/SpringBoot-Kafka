package com.example.kafka.service;

import com.example.kafka.config.KafkaTopicsProperties;
import com.example.kafka.dto.EmailEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

@Service
public class KafkaProducerService {


    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTopicsProperties topics;
    private final ObjectMapper objectMapper;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, KafkaTopicsProperties topics, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.topics = topics;
        this.objectMapper = objectMapper;
    }

    public void sendMessage(String message) {
        kafkaTemplate.send(topics.getTopic1(), message);
        kafkaTemplate.send(topics.getTopic2(), message);
        System.out.println("Message sent to topic: " + topics.getTopic1());
        System.out.println("Message sent to topic: " + topics.getTopic2());
    }

    public void send(String message) {
        kafkaTemplate.send(topics.getTopic2(), message)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        System.out.print("Failed to send message:");
                    }else{
                        System.out.println("Message sent to topic: " + topics.getTopic2());
                    }
                });
    }

    public void sendEmailEvent(EmailEvent emailEvent){

        try {
            if (emailEvent.getEventId() == null) {
                emailEvent.setEventId(UUID.randomUUID().toString());
            }

            String payload = objectMapper.writeValueAsString(emailEvent);

            kafkaTemplate
                    .send(topics.getTopic3(), emailEvent.getEventId(), payload)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                           System.out.println("Failed to send message");
                        } else {
                            System.out.println("Message sent");
                        }
                    });

        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize email event", e);
        }

    }


}
