package com.siven;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args){

        // 读取配置文件(.env)   ignoreIfMissing() 忽略没有的配置文件
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        // 把.env中的变量设置到环境变量中
        dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));

        SpringApplication.run(Application.class, args);
    }
}
