package com.siven.Bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.ai.tool.annotation.ToolParam;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequest {

    @ToolParam(description = "收件人邮箱")  // MCP工具的参数，根据描述能够做进一步的一个映射
    public String email;

    @ToolParam(description = "发送邮件的标题/主题")
    public String subject;

    @ToolParam(description = "发送邮件的信息/正文内容")
    public String message;
}
