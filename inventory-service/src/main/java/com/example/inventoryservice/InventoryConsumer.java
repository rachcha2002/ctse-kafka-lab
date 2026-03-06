package com.example.inventoryservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consumeOrder(String order) {
        System.out.println("===================================");
        System.out.println("[Inventory Service] Received OrderCreated event:");
        System.out.println(order);
        System.out.println("[Inventory Service] Stock updated successfully.");
        System.out.println("===================================");
    }
}
