package com.siven.service.impl;

import cn.hutool.json.JSONUtil;
import com.siven.bean.ChatEntity;
import com.siven.bean.ChatResponseEntity;
import com.siven.bean.SearchResult;
import com.siven.enums.SSEMsgType;
import com.siven.service.ChatService;
import com.siven.service.SesrXngService;
import com.siven.utils.SSEServer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.document.Document;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ChatServiceImpl implements ChatService {

    private ChatClient chatClient;

    @Resource
    private SesrXngService sesrXngService;

    // 记忆
    private ChatMemory chatMemory;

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
    public ChatServiceImpl(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools, ChatMemory chatMemory) {
        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(tools)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())  // 实现大模型记忆功能
                .defaultSystem(systemPrompt)
                .build();
    }

    @Override
    public String chatTest(String prompt) {

//        try {
//            Thread.sleep(6000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        return chatClient.prompt(prompt).call().content();

    }

    @Override
    public Flux<ChatClientResponse> streamResponse(String prompt) {

//        try {
//            Thread.sleep(6000);  // 等待6秒钟
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        return chatClient.prompt(prompt).stream().chatClientResponse();
    }

    @Override
    public Flux<String> streamStr(String prompt) {

//        try {
//            Thread.sleep(6000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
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


        String fullContent = list.stream().collect(Collectors.joining());

        ChatResponseEntity chatResponseEntity = new ChatResponseEntity(fullContent, botMsgId);

        SSEServer.sendMsg(userId, JSONUtil.toJsonStr(chatResponseEntity), SSEMsgType.FINISH);

    }


    // Dify 智能体引擎构建平台
    private static final String ragPROMPT = """
                                              基于上下文的知识库内容回答问题：
                                              【上下文】
                                              {context}
                                              
                                              【问题】
                                              {question}
                                              
                                              【输出】
                                              如果没有查到，请回复：不知道。
                                              如果查到，请回复具体的内容。不相关的近似内容不必提到。
                                              """;

    @Override
    public void daChatRagSearch(ChatEntity chatEntity, List<Document> ragContext){

        String userId = chatEntity.getCurrentUserName();
        String question = chatEntity.getMessage();
        String botMsgId = chatEntity.getBotMsgId();

        // 构建 ragPrompt
        String context = null;
        if(ragContext != null && ragContext.size() > 0){
            context = ragContext.stream().map(Document::getText).collect(Collectors.joining("\n"));
        }

        // 组装提示词
        Prompt prompt = new Prompt(ragPROMPT
                .replace("{context}", context)
                .replace("{question}", question));

        // 调用大模型
        Flux<String> stringFlux = chatClient.prompt(prompt).stream().content();

        List<String> list = stringFlux.toStream().map(chatResponse -> {
            String content = chatResponse.toString();
            SSEServer.sendMsg(userId, content, SSEMsgType.ADD);
            log.info("content：{}", content);
            return content;
        }).collect(Collectors.toList());


        String fullContent = list.stream().collect(Collectors.joining());

        ChatResponseEntity chatResponseEntity = new ChatResponseEntity(fullContent, botMsgId);

        SSEServer.sendMsg(userId, JSONUtil.toJsonStr(chatResponseEntity), SSEMsgType.FINISH);

    };

    private static final String sesrXngPROMPT = """
                                              你是一个互联网搜索大师，请基于以下互联网返回的结果作为上下文，根据你的理解结合用户的提问综合后，生成并且输出专业的回答：
                                              【上下文】
                                              {context}
                                              
                                              【问题】
                                              {question}
                                              
                                              【输出】
                                              如果没有查到，请回复：不知道。
                                              如果查到，请回复具体的内容。
                                              """;

    @Override
    public void daInternetSearch(ChatEntity chatEntity){

        String userId = chatEntity.getCurrentUserName();
        String question = chatEntity.getMessage();
        String botMsgId = chatEntity.getBotMsgId();

        List<SearchResult> searchResults = sesrXngService.search(question);

        String finalPrompt = buildSesrXngPrompt(question, searchResults);

//        System.out.println(finalPrompt);

        // 组装提示词
        Prompt prompt = new Prompt(finalPrompt);

        // 调用大模型
        Flux<String> stringFlux = chatClient.prompt(prompt).stream().content();

        List<String> list = stringFlux.toStream().map(chatResponse -> {
            String content = chatResponse.toString();
            SSEServer.sendMsg(userId, content, SSEMsgType.ADD);
            log.info("content：{}", content);
            return content;
        }).collect(Collectors.toList());


        String fullContent = list.stream().collect(Collectors.joining());

        ChatResponseEntity chatResponseEntity = new ChatResponseEntity(fullContent, botMsgId);

        SSEServer.sendMsg(userId, JSONUtil.toJsonStr(chatResponseEntity), SSEMsgType.FINISH);
    };

    private static String buildSesrXngPrompt(String question,List<SearchResult> searchResults){

        StringBuilder context = new StringBuilder();  // StringBuilder 提供比 String 更高效的多字符串拼接、修改和删除操作。

        System.out.println("searchResults：" + searchResults);

        searchResults.forEach(searchResult ->{
            context.append(String.format(
                    "<context>\n[来源] %s \n [摘要] %s \n </context>\n",
                    searchResult.getUrl(),
                    searchResult.getContent()));

        });

        return sesrXngPROMPT
                .replace("{context}", context)
                .replace("{question}", question);

    }
}
