package com.example.inventory.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {

    @KafkaListener(topics = "orders-topic", groupId = "inventory-group")
    public void consume(String message) {
        System.out.println("📦 [Inventory] Order received: " + message);
    }
}
