package com.example.register.Controller;

import com.example.register.Service.ChatBotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatBotController {

    @Autowired
    private ChatBotService chatBotService;

    @GetMapping("/chatbot/recommendation")
    public String getRecommendation(@RequestParam String budget,
                                    @RequestParam String type,
                                    @RequestParam String criteria) {
        return chatBotService.getRecommendation(budget, type, criteria);
    }
}