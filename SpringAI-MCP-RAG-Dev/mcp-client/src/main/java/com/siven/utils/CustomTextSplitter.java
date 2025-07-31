package com.siven.utils;

import org.springframework.ai.transformer.splitter.TextSplitter;

import java.util.List;

public class CustomTextSplitter extends TextSplitter {

    @Override
    protected List<String> splitText(String text) {
        return List.of(split(text));
    }

    public String[] split(String text){
        /**
         * 将文本按照多个换行符分割成段落数组
         *
         * @param text 需要分割的文本字符串
         * @return 按段落分割后的字符串数组，每个元素代表一个段落
         */
        return text.split("\\s*\\R\\s*\\R\\s*");

    }
}
