package com.siven.controller;

import com.siven.service.SesrXngService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("internet")
public class InternetController {

    @Resource
    private SesrXngService sesrXngService;

    // 测试交互式聊天
    @GetMapping("/test")
    public Object test(@RequestParam("query") String query){

        return sesrXngService.search(query);

    }




}
