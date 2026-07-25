package com.me.orderservice;

import jakarta.annotation.Resource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    // 注入配置类中注册的RestTemplate，不会产生循环依赖
    @Resource
    private RestTemplate restTemplate;


//    测试http://localhost:8002/getOrder?orderId=123&userId=456
    @GetMapping("/getOrder")
    public Map<String, Object> getOrder(Integer orderId, Integer userId) {

        Map<String, Object> order = new HashMap<>();
        order.put("orderId", orderId);
        order.put("orderName", "手机订单");
        // 跨服务 调用 8001 端口的用户服务接口
        String userUrl = "http://localhost:8001/getUser?userId=" + userId;
        Map userInfo = restTemplate.getForObject(userUrl, Map.class);
        order.put("userName", userInfo.get("userName"));
        return order;
    }
}
