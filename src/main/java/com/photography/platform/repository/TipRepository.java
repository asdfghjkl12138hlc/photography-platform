package com.photography.platform.repository;

import com.photography.platform.model.Tip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipRepository extends JpaRepository<Tip, Long> {

    List<Tip> findTop10ByOrderByCreatedAtDesc();
    
    List<Tip> findTop10ByOrderByReadCountDesc();
    
    List<Tip> findByTitleContaining(String keyword);
    
    List<Tip> findByAuthorId(Long authorId);
}