package com.siven.service.impl;

import cn.hutool.json.JSONUtil;
import com.siven.bean.SearchResult;
import com.siven.bean.SearchXNGResponse;
import com.siven.service.SesrXngService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SesrXngServiceImpl implements SesrXngService {

    @Value("${internet.websearch.searxng.url}")
    private String SEARXNG_URL;

    @Value("${internet.websearch.searxng.counts}")
    private Integer COUNT;

    private final OkHttpClient okHttpClient;

    @Override
    public List<SearchResult> search(String query) {

        // 构建URL
        HttpUrl url = HttpUrl.get(SEARXNG_URL)
                .newBuilder()
                .addQueryParameter("q", query)
                .addQueryParameter("format", "json")
                .build();

        log.info("搜索的url地址为"+url.url());

        // 构建request
        Request request = new Request.Builder()
                .url(url)
                .build();

        // 发送请求
        try (Response response = okHttpClient.newCall(request).execute()){

            // 判断请求是否成功
            if (!response.isSuccessful()) throw new RuntimeException("请求失败: HTTP" + response.code());

            // 获取响应体
            if (response.body() != null){
                String responseBody = response.body().string();

                SearchXNGResponse searchXNGResponse = JSONUtil.toBean(responseBody, SearchXNGResponse.class);

                return dealResults(searchXNGResponse.getResults());
            }
            log.error("搜索失败: " + response.message());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return Collections.emptyList();
    }

    // 限制返回结果集
    private List<SearchResult> dealResults(List<SearchResult> results){

        List<SearchResult> list = results.subList(0, Math.min(COUNT, results.size()))    // 哪个小取哪个
                                        .parallelStream()   // 并行处理,对大数据量处理好
                                        .sorted(Comparator.comparingDouble(SearchResult::getScore).reversed())  // 排序(升序)results.score
                                        .limit(COUNT).toList();  // 限制个数

        return list;

    }
}
