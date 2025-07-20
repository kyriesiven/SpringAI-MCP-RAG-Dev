package com.siven.controller;

import com.siven.enums.SSEMsgType;
import com.siven.utils.SSEServer;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;


@RestController
@RequestMapping("sse")
public class SSEController {

    // 前端发送连接的请求,连接SSE服务
    @GetMapping(path = "connect", produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
    public SseEmitter connect(@RequestParam String userId) {

        return SSEServer.connect(userId);

    }

    // SSE发送单个消息
    @GetMapping("sendMessage")
    public Object sendMessage(@RequestParam String userId, @RequestParam String message){
       SSEServer.sendMsg(userId, message, SSEMsgType.MESSAGE);
       return "ok";
    }

}
