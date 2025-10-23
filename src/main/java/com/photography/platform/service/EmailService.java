package com.photography.platform.service;

public interface EmailService {
    
    /**
     * 发送邮箱验证邮件
     * @param to 收件人邮箱
     * @param verificationToken 验证令牌
     */
    void sendVerificationEmail(String to, String verificationToken);
    
    /**
     * 发送密码重置邮件
     * @param to 收件人邮箱
     * @param resetToken 重置令牌
     */
    void sendPasswordResetEmail(String to, String resetToken);
}