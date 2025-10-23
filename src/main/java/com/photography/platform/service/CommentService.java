package com.photography.platform.service;

import com.photography.platform.model.Comment;
import com.photography.platform.model.User;
import com.photography.platform.repository.CommentRepository;
import com.photography.platform.repository.PhotoRepository;
import com.photography.platform.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private PhotoRepository photoRepository;
    
    @Autowired
    private PostRepository postRepository;

    @Transactional
    public Comment createComment(User author, String content, Long photoId, Long postId, Long parentCommentId) {
        Comment comment = new Comment();
        comment.setAuthor(author);
        comment.setContent(content);
        
        if (photoId != null) {
            comment.setPhoto(photoRepository.findById(photoId)
                .orElseThrow(() -> new IllegalArgumentException("照片不存在")));
        }
        
        if (postId != null) {
            comment.setPost(postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("动态不存在")));
        }
        
        if (parentCommentId != null) {
            comment.setParentComment(commentRepository.findById(parentCommentId)
                .orElseThrow(() -> new IllegalArgumentException("父评论不存在")));
        }
        
        return commentRepository.save(comment);
    }
    
    public List<Comment> getPhotoComments(Long photoId) {
        return commentRepository.findByPhotoId(photoId);
    }
    
    public List<Comment> getPostComments(Long postId) {
        return commentRepository.findByPostId(postId);
    }
    
    public List<Comment> getReplies(Long commentId) {
        return commentRepository.findByParentCommentId(commentId);
    }
    
    @Transactional
    public void deleteComment(Long commentId, User user) {
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new IllegalArgumentException("评论不存在"));
        
        // 检查权限
        if (!comment.getAuthor().getId().equals(user.getId()) && !user.getRole().equals(User.UserRole.ADMIN)) {
            throw new IllegalArgumentException("无权限删除此评论");
        }
        
        commentRepository.delete(comment);
    }
}