package com.photography.platform.repository;

import com.photography.platform.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    List<Equipment> findByType(Equipment.EquipmentType type);
    
    List<Equipment> findByBrand(String brand);
    
    List<Equipment> findTop10ByOrderByRatingDesc();
    
    List<Equipment> findByNameContaining(String keyword);
}