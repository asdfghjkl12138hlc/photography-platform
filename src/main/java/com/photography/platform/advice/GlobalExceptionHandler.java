package com.photography.platform.advice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 处理404错误
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handle404Error(NoHandlerFoundException ex, Model model) {
        logger.info("捕获到404错误: {}", ex.getRequestURL());
        
        model.addAttribute("status", 404);
        model.addAttribute("message", "页面未找到");
        model.addAttribute("timestamp", new Date());
        
        return "error";
    }
    
    // 处理所有其他异常
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleAllExceptions(Exception ex, Model model) {
        logger.error("捕获到异常: {}", ex.getMessage(), ex);
        
        model.addAttribute("status", 500);
        model.addAttribute("message", "服务器内部错误");
        model.addAttribute("timestamp", new Date());
        
        return "error";
    }
}