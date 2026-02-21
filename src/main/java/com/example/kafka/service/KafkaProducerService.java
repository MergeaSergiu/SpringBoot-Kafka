package com.example.kafka.service;

import com.example.kafka.config.KafkaTopicsProperties;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    /*private static final String TOPIC1 = "my_topics";
    private static final String TOPIC2 = "topic_2"; */
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTopicsProperties topics;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, KafkaTopicsProperties topics) {
        this.kafkaTemplate = kafkaTemplate;
        this.topics = topics;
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


}
