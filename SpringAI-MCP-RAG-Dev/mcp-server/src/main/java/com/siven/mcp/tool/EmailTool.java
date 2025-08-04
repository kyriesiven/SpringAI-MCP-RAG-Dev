package com.siven.mcp.tool;

import com.siven.Bean.EmailRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class EmailTool {

    private final JavaMailSender mailSender;
    private final String from;

    // 构造函数
    @Autowired
    public EmailTool(JavaMailSender mailSender, @Value("${spring.mail.username}") String from) {
        this.mailSender = mailSender;
        this.from = from;
    }

    @Tool(description = "给指定邮箱发送邮件信息，email为收件人邮箱，subject为邮件标题，message为邮件的内容")
    public void sendMailMessage(EmailRequest emailRequest) {

        log.info("========== 调用MCP工具—给指定邮箱发送邮件信息 ==========");
        log.info(String.format("========== 参数 emailRequest：%s ==========", emailRequest.toString()));

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);

            helper.setFrom(from);
            helper.setTo(emailRequest.getEmail());
            helper.setSubject(emailRequest.getSubject());
            helper.setText(emailRequest.getMessage());
            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            log.error("========== 发送邮箱失败 ==========");
            log.error("========== 错误信息:{} ==========", e.getMessage());
        }
    }


}
