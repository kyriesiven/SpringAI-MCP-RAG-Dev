package com.siven.controller;

import com.siven.bean.ChatEntity;
import com.siven.service.ChatService;
import com.siven.service.SesrXngService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internet")
public class InternetController {

    @Resource
    private SesrXngService sesrXngService;

    @Resource
    private ChatService chatService;

    @GetMapping("/test")
    public Object test(@RequestParam("query") String query){

        return sesrXngService.search(query);

    }

    @PostMapping("/search")
    public void search(@RequestBody ChatEntity chatEntity, HttpServletResponse response){

        response.setCharacterEncoding("UTF-8");
        chatService.daInternetSearch(chatEntity);

    }




}
