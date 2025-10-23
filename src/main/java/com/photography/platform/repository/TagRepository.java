package com.photography.platform.repository;

import com.photography.platform.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    Optional<Tag> findByName(String name);
    
    List<Tag> findTop20ByOrderByUsageCountDesc();
    
    boolean existsByName(String name);
}