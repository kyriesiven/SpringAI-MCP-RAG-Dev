package com.siven.enums;

// 发送SSE的消息类型


public enum SSEMsgType {

    MESSAGE("message", "单词发送的普通消息类型"),
    ADD("add", "消息追加，适用于流逝stream推送"),
    FINISH("finish", "消息完成"),
    CUSTOM_EVENT("custom_event", "用户自定义"),
    DONE("done", "消息完成");  // chatGLM





    public final String type;
    public final String value;

    SSEMsgType(String type, String value) {
        this.type = type;
        this.value = value;
    }

}
