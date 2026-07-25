package com.me.orderservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// 单独新建一个配置类，专门放Bean注册逻辑
@Configuration
public class RestTemplateConfig {

    // 注册用于跨服务调用的工具Bean
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
