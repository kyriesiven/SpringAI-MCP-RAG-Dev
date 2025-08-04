package com.siven.service.impl;


import com.siven.service.DocumentService;
import com.siven.utils.CustomTextSplitter;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.vectorstore.redis.RedisVectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService{

    private final RedisVectorStore redisVectorStore;

    @Override
    public List<Document> loadText(Resource resource, String fileName){

        // 加载读取文档
        // 创建TextReader实例用于读取资源文件
        TextReader textReader = new TextReader(resource);
        // 设置自定义元数据，将文件名存储到元数据中
        textReader.getCustomMetadata().put("fileName", fileName);
        // 读取并获取文档列表
        List<Document> documentList = textReader.get();

//        默认文本切分器
//        TokenTextSplitter tokenTextSplitter = new TokenTextSplitter();
//        List<Document> list = tokenTextSplitter.apply(documentList);


        // 自定义文本切分器
        CustomTextSplitter customTextSplitter = new CustomTextSplitter();
        List<Document> list = customTextSplitter.apply(documentList);


        System.out.println("List = " + list);

        // 向量存储
        redisVectorStore.add(list);

        return  documentList;
    }

    @Override
    public List<Document> doSearch(String question) {
        List<Document> list = redisVectorStore.similaritySearch(question);
        return list;
    }

}
