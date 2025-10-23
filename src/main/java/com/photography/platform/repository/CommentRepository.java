package com.photography.platform.repository;

import com.photography.platform.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPhotoId(Long photoId);
    
    List<Comment> findByPostId(Long postId);
    
    List<Comment> findByParentCommentId(Long parentCommentId);
    
    List<Comment> findByAuthorId(Long authorId);
}