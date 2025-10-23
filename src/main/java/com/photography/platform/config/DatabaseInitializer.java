package com.photography.platform.config;

import com.photography.platform.model.*;
import com.photography.platform.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.Date;

@Configuration
public class DatabaseInitializer {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PhotoRepository photoRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private TipRepository tipRepository;
    
    @Autowired
    private EquipmentRepository equipmentRepository;
    
    @Autowired
    private TagRepository tagRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            System.out.println("数据初始化开始...");
            
            // 简化初始化，只创建必要的管理员用户
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(User.UserRole.ADMIN);
                admin.setStatus(User.UserStatus.ACTIVE);
                admin.setCreatedAt(new Date());
                admin.setUpdatedAt(new Date());
                userRepository.save(admin);
                System.out.println("管理员用户创建成功");
            }
            
            System.out.println("数据初始化完成");
        };
    }
}