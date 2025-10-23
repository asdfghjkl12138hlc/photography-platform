package com.photography.platform.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class EmailConfig {
    
    private String baseUrl = "http://localhost:8080/api";
    
    private String emailSender = "noreply@photography-platform.com";
    
    private String emailSubjectPrefix = "[摄影爱好者平台]";
    
    public String getBaseUrl() {
        return baseUrl;
    }
    
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    
    public String getEmailSender() {
        return emailSender;
    }
    
    public void setEmailSender(String emailSender) {
        this.emailSender = emailSender;
    }
    
    public String getEmailSubjectPrefix() {
        return emailSubjectPrefix;
    }
    
    public void setEmailSubjectPrefix(String emailSubjectPrefix) {
        this.emailSubjectPrefix = emailSubjectPrefix;
    }
}