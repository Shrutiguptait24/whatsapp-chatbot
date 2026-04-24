package com.example.chatbot.Controller;

import com.example.chatbot.Model.MessageRequest;
import com.example.chatbot.Service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebHookController {

    private final ChatService chatService;

    public WebHookController(ChatService chatService){
        this.chatService = chatService;
    }

    @PostMapping("/webhook")
    public String getResponse(@RequestBody MessageRequest messageRequest){
        System.out.println("Received Message: " + messageRequest.getMessage());

        return chatService.getReply(messageRequest.getMessage());
    }

}
