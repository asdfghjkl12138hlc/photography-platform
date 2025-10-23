package com.photography.platform.service.impl;

import com.photography.platform.config.EmailConfig;
import com.photography.platform.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);
    
    private final EmailConfig emailConfig;
    
    @Autowired
    public EmailServiceImpl(EmailConfig emailConfig) {
        this.emailConfig = emailConfig;
    }
    
    @Override
    public void sendVerificationEmail(String to, String verificationToken) {
        // 构建验证链接
        String verificationUrl = emailConfig.getBaseUrl() + "/auth/verify-email/" + verificationToken;
        
        // 在实际应用中，这里应该使用JavaMailSender发送真实邮件
        // 简单起见，我们只是记录日志
        logger.info("发送验证邮件到: {}", to);
        logger.info("验证链接: {}", verificationUrl);
        
        // 邮件内容模板
        String emailContent = "尊敬的用户：\n\n"
                + "感谢您注册我们的摄影爱好者平台！请点击以下链接激活您的账号：\n"
                + verificationUrl + "\n\n"
                + "如果您没有注册过我们的平台，请忽略此邮件。\n\n"
                + "此致\n摄影爱好者平台团队";
        
        String subject = emailConfig.getEmailSubjectPrefix() + " 账号激活";
        
        logger.info("邮件主题: {}", subject);
        logger.info("邮件内容:\n{}", emailContent);
    }
    
    @Override
    public void sendPasswordResetEmail(String to, String resetToken) {
        // 构建重置密码链接
        String resetUrl = emailConfig.getBaseUrl() + "/auth/reset-password?token=" + resetToken;
        
        // 在实际应用中，这里应该使用JavaMailSender发送真实邮件
        // 简单起见，我们只是记录日志
        logger.info("发送密码重置邮件到: {}", to);
        logger.info("重置密码链接: {}", resetUrl);
        
        // 邮件内容模板
        String emailContent = "尊敬的用户：\n\n"
                + "您请求重置密码，请点击以下链接设置新密码：\n"
                + resetUrl + "\n\n"
                + "如果您没有请求重置密码，请忽略此邮件。\n\n"
                + "此致\n摄影爱好者平台团队";
        
        String subject = emailConfig.getEmailSubjectPrefix() + " 密码重置";
        
        logger.info("邮件内容:\n{}", emailContent);
    }
}