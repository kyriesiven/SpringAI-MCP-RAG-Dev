package com.siven.controller;

import com.siven.service.ChatService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("hello")
public class HelloController {

    @Resource
    private ChatService chatService;

    @GetMapping("world")
    public Object helloWorld(){
        return "hello siven";
    }

    // 测试交互式聊天
    @GetMapping("chat")
    public String chat(String msg){
        return chatService.chatTest(msg);
    }

    // 测试交互式聊天(流失JSON)
    @GetMapping("chat/stream/response")
    public Flux<ChatClientResponse> chatStreamResponse(String msg, HttpServletResponse response){
        response.setCharacterEncoding("UTF-8");
        return chatService.streamResponse(msg);
    }

    // 测试交互式聊天(流失JSON)
    @GetMapping("chat/stream/str")
    public Flux<String> chatStreamStr(String msg, HttpServletResponse response){
        response.setCharacterEncoding("UTF-8");
        return chatService.streamStr(msg);
    }

}
