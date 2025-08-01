package com.siven.controller;

import com.siven.bean.ChatEntity;
import com.siven.service.ChatService;
import com.siven.service.DocumentService;
import com.siven.utils.SivenResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("rag")
public class RagController {

    @Resource
    private DocumentService documentService;

    @Resource
    private ChatService chatService;

    // 测试交互式聊天
    @PostMapping("uploadRagDoc")    // @RequestParam("file")  与前端formData.append("file", params.file)对应
    public SivenResult uploadRagDoc(@RequestParam("file") MultipartFile file){

        List<Document> documentList = documentService.loadText(file.getResource(), file.getOriginalFilename());

        return SivenResult.ok(documentList);

    }

    // 执行文档搜索操作
    @GetMapping("doSearch")
    public SivenResult doSearch(@RequestParam String question){

        List<Document> documentList = documentService.doSearch(question);

        return SivenResult.ok(documentList);

    }

    // Rag知识库检索汇总给大模型输出
    @PostMapping("Search")
    public void Search(@RequestBody ChatEntity chatEntity, HttpServletResponse response){

        List<Document> list =documentService.doSearch(chatEntity.getMessage());
        response.setCharacterEncoding("UTF-8");
        chatService.daChatRagSearch(chatEntity, list);

    }



}
