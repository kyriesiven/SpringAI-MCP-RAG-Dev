package com.siven.service.impl;

import com.siven.bean.ChatEntity;
import com.siven.enums.SSEMsgType;
import com.siven.service.ChatService;

import com.siven.utils.SSEServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ChatServiceImpl implements ChatService {

    private ChatClient chatClient;

    private String systemPrompt =
                                """
                                    你是一个非常聪明的人工智能助手，可以帮我解决很多问题，我为你取一个名字，你的名字叫做‘Siven’
                                """;

    /**
     * 提示词三大类型
     * 1. system(提示词工程)
     * 2. user(用户问题)
     * 3. assistant(AI的回复)
     *
     */

    // 构造器注入，自动配置方式
    public ChatServiceImpl(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem(systemPrompt)
                .build();
    }

    @Override
    public String chatTest(String prompt) {

        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return chatClient.prompt(prompt).call().content();

    }

    @Override
    public Flux<ChatClientResponse> streamResponse(String prompt) {

        try {
            Thread.sleep(6000);  // 等待6秒钟
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return chatClient.prompt(prompt).stream().chatClientResponse();
    }

    @Override
    public Flux<String> streamStr(String prompt) {

        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return chatClient.prompt(prompt).stream().content();
    }

    @Override
    public void doChat(ChatEntity chatEntity) {

        String userId = chatEntity.getCurrentUserName();
        String prompt = chatEntity.getMessage();
        String botMsgId = chatEntity.getBotMsgId();

        Flux<String> stringFlux = chatClient.prompt(prompt).stream().content();

        List<String> list = stringFlux.toStream().map(chatResponse -> {
            String content = chatResponse.toString();
            SSEServer.sendMsg(userId, content, SSEMsgType.ADD);
            log.info("content：{}", content);
            return content;
        }).collect(Collectors.toList());

    }
}
