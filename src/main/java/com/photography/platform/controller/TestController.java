package com.photography.platform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    // 测试500错误
    @GetMapping("/test-error")
    public String testError() {
        // 故意抛出异常以测试500错误处理
        throw new RuntimeException("测试服务器错误");
    }
}