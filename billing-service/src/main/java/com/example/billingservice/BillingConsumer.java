package com.example.billingservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BillingConsumer {

    @KafkaListener(topics = "order-topic", groupId = "billing-group")
    public void consumeOrder(String order) {
        System.out.println("===================================");
        System.out.println("[Billing Service] Received OrderCreated event:");
        System.out.println(order);
        System.out.println("[Billing Service] Invoice generated successfully.");
        System.out.println("===================================");
    }
}
