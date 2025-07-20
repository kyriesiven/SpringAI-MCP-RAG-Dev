package com.siven.utils;


import com.siven.enums.SSEMsgType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

@Slf4j
public class SSEServer {

    // 存放所有用户
    private static final Map<String, SseEmitter> sseClients = new ConcurrentHashMap<>();

    // 连接SSE服务
    public static SseEmitter connect(String userId){

        // 设置超时时间， 0L表示不超时（永不过期）；默认30秒，超时未完成任务则会抛出异常
        SseEmitter sseEmitter = new SseEmitter(0L);

        // 注册回调方法
        // 超时回调
        sseEmitter.onTimeout(timeoutCallback(userId));
        // 连接完成回调
        sseEmitter.onCompletion(completionCallback(userId));
        // 错误回调
        sseEmitter.onError(errorCallback(userId));

        sseClients.put(userId, sseEmitter);

        log.info("SSE连接成功，连接的用户id为：{}", userId);

        return sseEmitter;

    }

    public static void sendMsg(String useId, String message, SSEMsgType msgType) {
        if (CollectionUtils.isEmpty(sseClients)){
            return;
        }

        if (sseClients.containsKey(useId)) {
            SseEmitter sseEmitter = sseClients.get(useId);
            sendEmitterMessage(sseEmitter, useId, message, msgType);
        }

    }

    // 通用发送消息
    private static void sendEmitterMessage(SseEmitter sseEmitter, String userId, String message, SSEMsgType msgType){

        try {
            SseEmitter.SseEventBuilder msgEvent = sseEmitter.event()
                    .id(userId)
                    .data(message)
                    .name(msgType.type);
            sseEmitter.send(msgEvent);
        } catch (Exception e) {
            log.error("SSE异常...{}",e.getMessage());
            remove(userId);
        }
    }

    public static Runnable timeoutCallback(String userId){
        return () -> {
            log.info("SSE超时...");
            // 移除用户
            remove(userId);
        };
    }

    public static Runnable completionCallback(String userId){
        return () -> {
            log.info("SSE完成...");
            // 移除用户
            remove(userId);
        };
    }

    public static Consumer<Throwable> errorCallback(String userId){
        return Throwable -> {
            log.info("SSE异常...");
            // 移除用户
            remove(userId);
        };
    }

    public static void remove(String userId){
        // 移除用户
        sseClients.remove(userId);
        log.info("SSE连接被移除，移除的用户id为：{}", userId);
    }

}
