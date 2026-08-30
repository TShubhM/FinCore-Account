package com.FinCore.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "demo-topic", groupId = "fincore-group")
    public void consume(ConsumerRecord<String, String> record) {
        System.out.println("Received: " + record.value());
        System.out.println("Offset: " + record.offset());
        System.out.println("Partition: " + record.partition());
    }
}