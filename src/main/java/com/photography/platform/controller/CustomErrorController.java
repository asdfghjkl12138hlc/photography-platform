package com.photography.platform.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CustomErrorController implements ErrorController {

    private static final Logger logger = LoggerFactory.getLogger(CustomErrorController.class);

    @RequestMapping("/error")
    @ResponseBody
    public String handleError(HttpServletRequest request, HttpServletResponse response) {
        logger.info("自定义错误控制器被调用，请求URI: {}", request.getRequestURI());
        
        // 获取状态码
        Integer statusCode = null;
        
        // 尝试从请求属性获取状态码
        try {
            statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
            logger.info("尝试获取 jakarta.servlet.error.status_code: {}", statusCode);
        } catch (Exception e) {
            logger.error("获取 jakarta.servlet.error.status_code 失败: {}", e.getMessage());
        }
        
        // 如果没获取到，尝试javax前缀
        if (statusCode == null) {
            try {
                statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
                logger.info("尝试获取 javax.servlet.error.status_code: {}", statusCode);
            } catch (Exception e) {
                logger.error("获取 javax.servlet.error.status_code 失败: {}", e.getMessage());
            }
        }
        
        // 获取异常信息
        Throwable throwable = (Throwable) request.getAttribute("jakarta.servlet.error.exception");
        if (throwable == null) {
            throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");
        }
        
        // 检查是否有异常，如果有异常但状态码不是500，强制设置为500
        if (throwable != null && (statusCode == null || statusCode != 500)) {
            statusCode = 500;
            logger.info("发现异常，强制设置状态码为500");
        }
        
        // 如果状态码为200，可能是异常处理的问题，设置为500
        if (statusCode != null && statusCode == 200) {
            statusCode = 500;
            logger.info("状态码为200，强制设置为500");
        }
        
        // 如果还是没有状态码，默认500
        if (statusCode == null) {
            statusCode = 500;
            logger.info("未找到状态码，默认设置为500");
        }
        
        // 设置响应状态码
        response.setStatus(statusCode);
        
        // 根据状态码设置错误信息
        String errorMessage;
        switch (statusCode) {
            case 404:
                errorMessage = "页面未找到 - 您请求的资源不存在";
                break;
            case 403:
                errorMessage = "访问被拒绝 - 您没有权限访问此资源";
                break;
            case 401:
                errorMessage = "未授权 - 请先登录";
                break;
            case 500:
                errorMessage = "服务器内部错误 - 请稍后再试";
                // 如果有异常，记录异常信息
                if (throwable != null) {
                    logger.error("服务器异常: {}", throwable.getMessage(), throwable);
                }
                break;
            default:
                errorMessage = "发生错误 - 错误代码: " + statusCode;
        }
        
        logger.error("错误状态码: {}, 错误信息: {}", statusCode, errorMessage);
        
        // 直接返回HTML响应，不依赖模板引擎
        String html = "<!DOCTYPE html>\n" +
                      "<html lang=\"zh-CN\">\n" +
                      "<head>\n" +
                      "    <meta charset=\"UTF-8\">\n" +
                      "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                      "    <title>错误页面</title>\n" +
                      "    <style>\n" +
                      "        body { font-family: Arial, sans-serif; text-align: center; padding: 50px; background-color: #f5f5f5; }\n" +
                      "        .error-container { background-color: white; padding: 40px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); display: inline-block; }\n" +
                      "        h1 { color: #e53e3e; font-size: 3em; margin-bottom: 20px; }\n" +
                      "        p { color: #4a5568; font-size: 1.2em; }\n" +
                      "        .back-home { margin-top: 30px; }\n" +
                      "        .back-home a { color: #3182ce; text-decoration: none; font-weight: bold; }\n" +
                      "        .back-home a:hover { text-decoration: underline; }\n" +
                      "    </style>\n" +
                      "</head>\n" +
                      "<body>\n" +
                      "    <div class=\"error-container\">\n" +
                      "        <h1>" + statusCode + "</h1>\n" +
                      "        <p>" + errorMessage + "</p>\n" +
                      "        <div class=\"back-home\">\n" +
                      "            <a href=\"/api\">返回首页</a>\n" +
                      "        </div>\n" +
                      "    </div>\n" +
                      "</body>\n" +
                      "</html>";
        
        return html;
    }
    
    public String getErrorPath() {
        return "/error";
    }
}