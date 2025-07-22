package com.siven.service;

import com.siven.bean.ChatEntity;
import org.springframework.ai.chat.client.ChatClientResponse;
import reactor.core.publisher.Flux;

public interface ChatService {

    // 测试大模型交互聊天
    public String chatTest(String prompt);

    // 测试大模型流式交互聊天(流失响应JSON)
    public Flux<ChatClientResponse> streamResponse(String prompt);

    // 测试大模型流式交互聊天(流失响应String)
    public Flux<String> streamStr(String prompt);

    // 和大模型交互
    public void doChat(ChatEntity chatEntity);

}
