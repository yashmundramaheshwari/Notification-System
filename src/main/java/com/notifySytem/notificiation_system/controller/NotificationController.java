package com.notifySytem.notificiation_system.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationController {

    // server application
    ///app/sendMessage client send the message
    @MessageMapping("/sendMessage")
    @SendTo("/topic/notifications") // prefix should be topic because we defined in configuration
                                    // file that's why
    public String sendMessage(String message){
        System.out.println("message: " + message);
        return message;
    }
}
