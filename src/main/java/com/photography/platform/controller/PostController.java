package com.photography.platform.controller;

import com.photography.platform.dto.PostCreateDTO;
import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.model.Post;
import com.photography.platform.model.User;
import com.photography.platform.repository.UserRepository;
import com.photography.platform.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createPost(
            Authentication authentication,
            @Valid @RequestBody PostCreateDTO createDTO) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Post post = postService.createPost(user, createDTO);
            return ResponseEntity.ok(ResponseDTO.success(post, "发布成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @GetMapping("/recent")
    public ResponseEntity<?> getRecentPosts() {
        List<Post> posts = postService.getRecentPosts(20);
        return ResponseEntity.ok(ResponseDTO.success(posts));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserPosts(@PathVariable Long userId) {
        List<Post> posts = postService.getUserPosts(userId);
        return ResponseEntity.ok(ResponseDTO.success(posts));
    }

    @GetMapping("/popular")
    public ResponseEntity<?> getPopularPosts() {
        List<Post> posts = postService.findPopularPosts(10);
        return ResponseEntity.ok(ResponseDTO.success(posts));
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<?> likePost(@PathVariable Long id) {
        try {
            postService.likePost(id);
            return ResponseEntity.ok(ResponseDTO.success(null, "点赞成功"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
}