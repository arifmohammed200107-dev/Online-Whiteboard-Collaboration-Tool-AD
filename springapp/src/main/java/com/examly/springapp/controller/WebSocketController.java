package com.examly.springapp.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;
import java.util.HashMap;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
public class WebSocketController {

    @MessageMapping("/collaboration/draw")
    @SendTo("/topic/draw")
    public String handleDrawingAction(@Payload String message) {
        return message;
    }

    @MessageMapping("/collaboration/cursor")
    @SendTo("/topic/cursor")
    public String handleCursorMove(@Payload String message) {
        return message;
    }

    @MessageMapping("/collaboration/presence")
    @SendTo("/topic/presence")
    public String handleUserPresence(@Payload String message) {
        return message;
    }

    @GetMapping("/api/ws/status")
    public ResponseEntity<Map<String, String>> getWsStatus() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "Active");
        status.put("protocol", "STOMP");
        return ResponseEntity.ok(status);
    }
}
