package com.siven.service;


import com.siven.bean.SearchResult;

import java.util.List;

public interface SesrXngService {

    /**
     * 调用本地搜索引擎searxng进行搜索
     * @param query
     * @return List<SearchResult>
     */
    public List<SearchResult> search(String query);

}
