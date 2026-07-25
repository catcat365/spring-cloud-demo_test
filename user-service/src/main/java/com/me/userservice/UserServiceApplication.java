package com.me.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@SpringBootApplication
@RestController
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    // 对外提供查询用户的接口，返回用户ID和用户名
    @GetMapping("/getUser")
    public Map<String, Object> getUser(Integer userId) {
        Map<String, Object> user = new HashMap<>();
        user.put("userId", userId);
        user.put("userName", "张三");
        return user;
    }
}
