package com.photography.platform.controller;

import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.dto.UserLoginDTO;
import com.photography.platform.dto.UserRegisterDTO;
import com.photography.platform.dto.ForgotPasswordDTO;
import com.photography.platform.dto.ResetPasswordDTO;
import com.photography.platform.model.User;
import com.photography.platform.config.JwtUtils;
import com.photography.platform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegisterDTO registerDTO) {
        try {
            User user = userService.registerUser(registerDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "注册成功，请检查邮箱进行验证");
            response.put("userId", user.getId());
            return ResponseEntity.ok(ResponseDTO.success(response));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody UserLoginDTO loginDTO) {
        try {
            // 先查找用户，确认存在
            User user = userService.findByUsernameOrEmail(loginDTO.getUsernameOrEmail())
                .orElseThrow(() -> new BadCredentialsException("登录失败，用户名或密码错误"));
            
            // 检查用户状态
            if (user.getStatus() != User.UserStatus.ACTIVE) {
                return ResponseEntity.status(403).body(ResponseDTO.error("账号未激活或已被禁用"));
            }
            
            // 直接验证密码
            boolean passwordMatches = passwordEncoder.matches(loginDTO.getPassword(), user.getPassword());
            if (!passwordMatches) {
                return ResponseEntity.badRequest().body(ResponseDTO.error("登录失败，用户名或密码错误"));
            }
            
            // 手动创建认证对象，不依赖AuthenticationManager
            List<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
            );
            
            // 创建UserDetails对象
            UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                authorities
            );
            
            // 创建认证令牌
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,  // 密码不需要存储在认证对象中
                authorities
            );
            
            // 设置认证信息到SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 生成JWT token
            String token = jwtUtils.generateJwtToken(user.getUsername(), user.getId(), user.getRole().name());

            // 创建安全的用户响应对象，不包含敏感信息
            Map<String, Object> userResponse = new HashMap<>();
            userResponse.put("id", user.getId());
            userResponse.put("username", user.getUsername());
            userResponse.put("email", user.getEmail());
            userResponse.put("role", user.getRole());
            userResponse.put("status", user.getStatus());
            userResponse.put("createdAt", user.getCreatedAt());
            userResponse.put("updatedAt", user.getUpdatedAt());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("user", userResponse);
            
            return ResponseEntity.ok(ResponseDTO.success(response, "登录成功"));
        } catch (BadCredentialsException e) {
            // 处理密码错误的情况
            return ResponseEntity.badRequest().body(ResponseDTO.error("登录失败，用户名或密码错误"));
        } catch (DisabledException e) {
            // 处理账号被禁用的情况
            return ResponseEntity.status(403).body(ResponseDTO.error("账号已被禁用"));
        } catch (Exception e) {
            // 处理其他异常
            return ResponseEntity.badRequest().body(ResponseDTO.error("登录失败，用户名或密码错误"));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        // 从SecurityContext获取认证信息，更可靠的方式
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body(ResponseDTO.error("未认证"));
        }
        
        try {
            String username = authentication.getName();
            User user = userService.findByUsernameOrEmail(username)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
            
            // 创建安全的用户响应对象，不包含敏感信息
            Map<String, Object> userResponse = new HashMap<>();
            userResponse.put("id", user.getId());
            userResponse.put("username", user.getUsername());
            userResponse.put("email", user.getEmail());
            userResponse.put("role", user.getRole());
            userResponse.put("status", user.getStatus());
            userResponse.put("createdAt", user.getCreatedAt());
            userResponse.put("updatedAt", user.getUpdatedAt());
            
            return ResponseEntity.ok(ResponseDTO.success(userResponse));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseDTO.error("获取用户信息失败"));
        }
    }
    
    @GetMapping("/verify-email/{token}")
    public ResponseEntity<?> verifyEmail(@PathVariable String token) {
        try {
            userService.verifyUser(token);
            return ResponseEntity.ok(ResponseDTO.success(null, "邮箱验证成功，账号已激活"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@Valid @RequestBody ForgotPasswordDTO forgotPasswordDTO) {
        try {
            String resetToken = userService.forgotPassword(forgotPasswordDTO.getEmail());
            // 在实际应用中，这里应该发送邮件给用户
            // 简单起见，我们直接返回成功消息
            Map<String, Object> response = new HashMap<>();
            response.put("message", "重置密码链接已发送到您的邮箱");
            // 仅用于开发测试，生产环境不应返回令牌
            response.put("resetToken", resetToken);
            return ResponseEntity.ok(ResponseDTO.success(response));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
    
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@Valid @RequestBody ResetPasswordDTO resetPasswordDTO) {
        try {
            // 验证两次密码是否一致
            if (!resetPasswordDTO.isPasswordsMatch()) {
                return ResponseEntity.badRequest().body(ResponseDTO.error("两次输入的密码不一致"));
            }
            
            userService.resetPassword(resetPasswordDTO.getToken(), resetPasswordDTO.getNewPassword());
            return ResponseEntity.ok(ResponseDTO.success(null, "密码重置成功，请使用新密码登录"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
    
    // 临时调试端点，用于测试用户查找和密码验证
    @PostMapping("/debug-login")
    public ResponseEntity<?> debugLogin(@RequestBody UserLoginDTO loginDTO) {
        try {
            Map<String, Object> debugInfo = new HashMap<>();
            
            // 查找用户
            Optional<User> userOpt = userService.findByUsernameOrEmail(loginDTO.getUsernameOrEmail());
            debugInfo.put("userExists", userOpt.isPresent());
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                debugInfo.put("username", user.getUsername());
                debugInfo.put("email", user.getEmail());
                debugInfo.put("status", user.getStatus());
                debugInfo.put("passwordEncoded", user.getPassword());
                debugInfo.put("passwordLength", user.getPassword().length());
                
                // 直接测试密码匹配
                boolean passwordMatches = passwordEncoder.matches(loginDTO.getPassword(), user.getPassword());
                debugInfo.put("passwordMatches", passwordMatches);
            }
            
            return ResponseEntity.ok(ResponseDTO.success(debugInfo, "调试信息获取成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error("调试失败: " + e.getMessage()));
        }
    }
}