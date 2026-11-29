package com.apt.client;

import java.lang.reflect.Type;
import java.util.Scanner;

import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import jakarta.websocket.WebSocketContainer;

public class RealTimeClient {
    public static void main(String[] args) {
   
    	WebSocketClient client = new StandardWebSocketClient(); 
    	WebSocketStompClient stompClient = new WebSocketStompClient(client);
    	stompClient.setMessageConverter(new StringMessageConverter());

        stompClient.connect("ws://localhost:8080/ws", new StompSessionHandlerAdapter() {
            @Override
            public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
                session.subscribe("/topic/orders", new StompFrameHandler() {
                    @Override
                    public Type getPayloadType(StompHeaders headers) { return String.class; }

                    @Override
                    public void handleFrame(StompHeaders headers, Object payload) {
                        System.out.println(">>> REAL-TIME NOTIFICATION: " + payload);
                    }
                });
            }
        });
        
        new Scanner(System.in).nextLine(); // Keep alive
    }
}