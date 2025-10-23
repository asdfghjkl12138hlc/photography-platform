package com.photography.platform.repository;

import com.photography.platform.model.Photo;
import com.photography.platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PhotoRepository extends JpaRepository<Photo, Long>, JpaSpecificationExecutor<Photo> {

    @Query("SELECT p FROM Photo p WHERE p.author.id = :authorId")
    List<Photo> findByAuthorId(Long authorId);
    
    @Query("SELECT p FROM Photo p ORDER BY p.likes DESC LIMIT 10")
    List<Photo> findFeaturedPhotos();
    
    @Query("SELECT p FROM Photo p ORDER BY p.createdAt DESC LIMIT 10")
    List<Photo> findRecentPhotos();
    
    @Query("SELECT p FROM Photo p WHERE p.title LIKE %:search% OR p.description LIKE %:search%")
    List<Photo> searchPhotos(String search);
    
    @Query("SELECT p FROM Photo p JOIN p.tags t WHERE t.name = :tagName")
    List<Photo> findPhotosByTag(String tagName);
    
    @Query("SELECT p FROM Photo p WHERE p.id = :id AND p.author = :author")
    Optional<Photo> findPhotoByIdAndAuthor(Long id, User author);
}