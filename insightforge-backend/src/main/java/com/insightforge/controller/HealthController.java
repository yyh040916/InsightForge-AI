package com.insightforge.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController//RestController是一个组合注解，它结合了@Controller和@ResponseBody的功能，表示该类是一个控制器，并且返回的对象会自动序列化为JSON格式。
@RequestMapping("/api")//RequestMapping注解用于映射HTTP请求到处理方法上，这里指定了基础路径为"/api"。
public class HealthController {
    @GetMapping("/health")
    public Map<String, Object> health() {//GetMapping注解用于处理HTTP GET请求，这里指定了路径为"/health"。
        return Map.of(
                "status", "ok",
                "name", "InsightForge AI"
        );
    }
}
