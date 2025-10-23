package com.photography.platform.controller;

import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.model.Tip;
import com.photography.platform.model.User;
import com.photography.platform.repository.UserRepository;
import com.photography.platform.service.TipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tips")
public class TipController {

    @Autowired
    private TipService tipService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createTip(
            Authentication authentication,
            @RequestBody Tip tip) {
        try {
            User user = userRepository.findByUsernameOrEmail(authentication.getName(), authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Tip createdTip = tipService.createTip(user, tip);
            return ResponseEntity.ok(ResponseDTO.success(createdTip, "创建成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @GetMapping("/recent")
    public ResponseEntity<?> getRecentTips() {
        List<Tip> tips = tipService.getRecentTips();
        return ResponseEntity.ok(ResponseDTO.success(tips));
    }

    @GetMapping("/popular")
    public ResponseEntity<?> getPopularTips() {
        List<Tip> tips = tipService.getPopularTips();
        return ResponseEntity.ok(ResponseDTO.success(tips));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTipById(@PathVariable Long id) {
        return tipService.getTipById(id)
            .map(tip -> {
                tipService.incrementReadCount(id);
                return ResponseEntity.ok(ResponseDTO.success(tip));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchTips(@RequestParam String keyword) {
        List<Tip> tips = tipService.searchTips(keyword);
        return ResponseEntity.ok(ResponseDTO.success(tips));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserTips(@PathVariable Long userId) {
        List<Tip> tips = tipService.getUserTips(userId);
        return ResponseEntity.ok(ResponseDTO.success(tips));
    }
}