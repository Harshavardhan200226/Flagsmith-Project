package com.apt.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class MySqlBinlogService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostConstruct
    public void connectToBinlog() {
        BinaryLogClient client = new BinaryLogClient("localhost", 3306, "root", "password");
        
        client.registerEventListener(event -> {
            EventData data = event.getData();

            if (data instanceof WriteRowsEventData) {
                // Handle INSERT
                messagingTemplate.convertAndSend("/topic/orders", "New Order Added!");
            } else if (data instanceof UpdateRowsEventData) {
                // Handle UPDATE
                messagingTemplate.convertAndSend("/topic/orders", "Order Updated!");
            }
        });

        new Thread(() -> {
            try {
                client.connect();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
