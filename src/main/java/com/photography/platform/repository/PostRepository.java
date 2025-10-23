package com.photography.platform.repository;

import com.photography.platform.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("SELECT p FROM Post p WHERE p.author.id = :authorId")
    List<Post> findByAuthorId(Long authorId);
    
    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC LIMIT 20")
    List<Post> findTopPosts();
    
    @Query("SELECT p FROM Post p JOIN p.tags t WHERE t.name = :tagName")
    List<Post> findPostsByTag(String tagName);
    
    @Query("SELECT p FROM Post p WHERE p.likesCount >= :minLikes ORDER BY p.likesCount DESC")
    List<Post> findPopularPosts(int minLikes);
}