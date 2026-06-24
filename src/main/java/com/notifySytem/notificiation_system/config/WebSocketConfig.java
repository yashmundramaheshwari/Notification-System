package com.notifySytem.notificiation_system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/* this enables web socket message broker annotation manage
the message broker available and implement websocketmessageBrokerconfigurer
*/
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    // this 2 methods we need to override to enable the messagebroker
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic"); // to create channel like cricket/swiggy/netflix
        registry.setApplicationDestinationPrefixes("/app"); // for client or end user URL
//        WebSocketMessageBrokerConfigurer.super.configureMessageBroker(registry);
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")  // add point to see the end url
                .setAllowedOrigins("http://localhost:63342")     // origin is for port number
                .withSockJS();              // sock js is for fallback because some of the browser doesn't support
//        WebSocketMessageBrokerConfigurer.super.registerStompEndpoints(registry);
    }
}
