package com.photography.platform.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;

import java.util.Properties;

@Configuration
public class CustomErrorConfig {
    private static final Logger logger = LoggerFactory.getLogger(CustomErrorConfig.class);

    @Bean
    public HandlerExceptionResolver customExceptionResolver() {
        logger.info("配置自定义异常解析器");
        SimpleMappingExceptionResolver resolver = new SimpleMappingExceptionResolver();
        
        // 配置异常映射
        Properties mappings = new Properties();
        mappings.put("java.lang.Exception", "error");
        mappings.put("java.lang.RuntimeException", "error");
        resolver.setExceptionMappings(mappings);
        
        // 设置默认错误视图
        resolver.setDefaultErrorView("error");
        
        // 设置状态码
        Properties statusCodes = new Properties();
        statusCodes.put("error", "404");
        resolver.setStatusCodes(statusCodes);
        
        return resolver;
    }
}