package com.photography.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {

    // 处理根路径请求
    @GetMapping("/")
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("摄影爱好者平台后端API服务运行正常");
    }

    // 健康检查端点
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}