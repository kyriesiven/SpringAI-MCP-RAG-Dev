package com.siven.controller;

import com.siven.bean.ChatEntity;
import com.siven.service.ChatService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("chat")
public class ChatController {

    @Resource
    private ChatService chatService;

    // 测试交互式聊天
    @PostMapping("doChat")
    public void doChat(@RequestBody ChatEntity chatEntity){

        chatService.doChat(chatEntity);

    }


}
