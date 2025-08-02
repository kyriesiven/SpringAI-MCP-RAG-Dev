package com.siven.mcp.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@Slf4j
public class DateTool {

    @Tool(description = "获取当前时间")   // 前端用户描述的question，大模型会匹配description然后调用工具
    public String getCurrentTime() {

        log.info("========== 调用MCP工具—获取当前时间 ==========");

        String currentTime = String.format("当前时间：%s",
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        return currentTime;
    }

}
