package com.siven.controller;

import com.siven.bean.ChatEntity;
import com.siven.service.ChatService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
