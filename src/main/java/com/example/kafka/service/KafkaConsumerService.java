package com.example.kafka.service;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {


    @KafkaListener(topics = "${app.kafka.topics.topic1}", groupId = "group_id")
    public void consume(String message) {
        if(message.contains("fail")){
            throw new RuntimeException("Processing failed");
        }
        System.out.println("Message received from topic1: " + message);
    }

    @KafkaListener(topics = "${app.kafka.topics.topic2}", groupId = "group_id")
    public void consume2(String message) {
        if(message.contains("fail")){
            throw new RuntimeException("Processing failed");
        }
        System.out.println("Message received from topic2: " + message);
    }


    public void consume3(String message) {
        if(message.contains("fail")){
            throw new RuntimeException("Processing failed");
        }

    }
}
