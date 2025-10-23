package com.photography.platform.controller;

import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.model.Comment;
import com.photography.platform.model.User;
import com.photography.platform.repository.UserRepository;
import com.photography.platform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createComment(
            Authentication authentication,
            @RequestBody Map<String, Object> requestBody) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            String content = (String) requestBody.get("content");
            Long photoId = requestBody.get("photoId") != null ? Long.valueOf(requestBody.get("photoId").toString()) : null;
            Long postId = requestBody.get("postId") != null ? Long.valueOf(requestBody.get("postId").toString()) : null;
            Long parentCommentId = requestBody.get("parentCommentId") != null ? Long.valueOf(requestBody.get("parentCommentId").toString()) : null;
            
            Comment comment = commentService.createComment(user, content, photoId, postId, parentCommentId);
            return ResponseEntity.ok(ResponseDTO.success(comment, "评论成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @GetMapping("/photo/{photoId}")
    public ResponseEntity<?> getPhotoComments(@PathVariable Long photoId) {
        List<Comment> comments = commentService.getPhotoComments(photoId);
        return ResponseEntity.ok(ResponseDTO.success(comments));
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<?> getPostComments(@PathVariable Long postId) {
        List<Comment> comments = commentService.getPostComments(postId);
        return ResponseEntity.ok(ResponseDTO.success(comments));
    }

    @GetMapping("/{commentId}/replies")
    public ResponseEntity<?> getReplies(@PathVariable Long commentId) {
        List<Comment> replies = commentService.getReplies(commentId);
        return ResponseEntity.ok(ResponseDTO.success(replies));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id, Authentication authentication) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            commentService.deleteComment(id, user);
            return ResponseEntity.ok(ResponseDTO.success(null, "删除成功"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
}