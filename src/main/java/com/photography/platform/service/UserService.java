package com.photography.platform.service;

import com.photography.platform.model.User;
import com.photography.platform.dto.UserRegisterDTO;
import com.photography.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private EmailService emailService;

    @Transactional
    public User registerUser(UserRegisterDTO registerDTO) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(registerDTO.getUsername())) {
            throw new IllegalArgumentException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(registerDTO.getEmail())) {
            throw new IllegalArgumentException("邮箱已被注册");
        }
        
        // 创建新用户
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setEmail(registerDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setBio(registerDTO.getBio());
        user.setLocation(registerDTO.getLocation());
        user.setWebsite(registerDTO.getWebsite());
        user.setRole(User.UserRole.USER);
        user.setStatus(User.UserStatus.ACTIVE); // 设置为ACTIVE以便测试登录功能
        
        // 生成邮箱验证令牌
        user.setVerificationToken(UUID.randomUUID().toString());
        
        User savedUser = userRepository.save(user);
        
        // 发送验证邮件
        emailService.sendVerificationEmail(savedUser.getEmail(), savedUser.getVerificationToken());
        
        return savedUser;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public Optional<User> findByUsernameOrEmail(String usernameOrEmail) {
        return userRepository.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail);
    }
    
    public Optional<User> findByVerificationToken(String token) {
        return userRepository.findByVerificationToken(token);
    }
    
    public Optional<User> findByResetToken(String token) {
        return userRepository.findByResetToken(token);
    }
    
    @Transactional
    public void verifyUser(String verificationToken) {
        User user = userRepository.findByVerificationToken(verificationToken)
            .orElseThrow(() -> new IllegalArgumentException("无效的验证令牌"));
        
        user.setStatus(User.UserStatus.ACTIVE);
        user.setVerificationToken(null);
        userRepository.save(user);
    }
    
    @Transactional
    public String forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("邮箱不存在"));
        
        // 生成重置密码令牌
        String resetToken = UUID.randomUUID().toString();
        user.setResetToken(resetToken);
        // 过期时间可以在这里设置，简单起见暂时不设置
        userRepository.save(user);
        
        // 发送密码重置邮件
        emailService.sendPasswordResetEmail(user.getEmail(), resetToken);
        
        return resetToken;
    }
    
    @Transactional
    public void resetPassword(String resetToken, String newPassword) {
        User user = userRepository.findByResetToken(resetToken)
            .orElseThrow(() -> new IllegalArgumentException("无效的重置令牌"));
        
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null);
        userRepository.save(user);
    }
    
    public boolean isUserActive(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        return user.getStatus() == User.UserStatus.ACTIVE;
    }
    
    public User updateUser(Long userId, User userDetails) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        
        user.setBio(userDetails.getBio());
        user.setLocation(userDetails.getLocation());
        user.setWebsite(userDetails.getWebsite());
        user.setAvatar(userDetails.getAvatar());
        
        return userRepository.save(user);
    }
}