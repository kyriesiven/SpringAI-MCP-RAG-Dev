package com.siven;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${website.domain}")
    private String domain;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // 允许跨域访问所有路径
                .allowedOrigins(domain)
                .allowedMethods("*")  // 允许所有请求方法"GET", "POST", "PUT", "DELETE", "OPTIONS"
                .allowedHeaders("*")  // 允许所有请求头
                .allowCredentials(true)
                .maxAge(60 * 60);
    }


}
