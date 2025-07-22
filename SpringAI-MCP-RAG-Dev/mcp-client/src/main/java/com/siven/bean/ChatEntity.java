package com.siven.bean;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data               // 自动生成 getter/setter/toString/equals/hashCode
@ToString           // 自动生成 toString() 方法（@Data 已包含，可省略）
@AllArgsConstructor // 全参构造方法
@NoArgsConstructor  // 无参构造方法
public class ChatEntity {

    private String currentUserName;  // 当前用户名
    private String message;         // 消息内容
    private String botMsgId;        // 机器人消息ID
}
