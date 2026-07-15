package com.examly.springapp.configuration;

import com.examly.springapp.websocket.WhiteboardSocketHandler;
import com.examly.springapp.websocket.CursorHandler;
import com.examly.springapp.websocket.PresenceHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
@EnableWebSocket
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer, WebSocketConfigurer {

    private final WhiteboardSocketHandler whiteboardSocketHandler;
    private final CursorHandler cursorHandler;
    private final PresenceHandler presenceHandler;

    public WebSocketConfig(WhiteboardSocketHandler whiteboardSocketHandler,
                           CursorHandler cursorHandler,
                           PresenceHandler presenceHandler) {
        this.whiteboardSocketHandler = whiteboardSocketHandler;
        this.cursorHandler = cursorHandler;
        this.presenceHandler = presenceHandler;
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic", "/queue");
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws/collaboration")
                .setAllowedOriginPatterns("*")
                .withSockJS();
        registry.addEndpoint("/ws/collaboration-raw")
                .setAllowedOriginPatterns("*");
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(whiteboardSocketHandler, "/ws/whiteboard")
                .setAllowedOrigins("*");
        registry.addHandler(cursorHandler, "/ws/cursor")
                .setAllowedOrigins("*");
        registry.addHandler(presenceHandler, "/ws/presence")
                .setAllowedOrigins("*");
    }
}
