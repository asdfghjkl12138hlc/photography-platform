package com.photography.platform.service;

import com.photography.platform.model.Equipment;
import com.photography.platform.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    public Equipment createEquipment(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }
    
    public List<Equipment> getTopRatedEquipment() {
        return equipmentRepository.findTop10ByOrderByRatingDesc();
    }
    
    public List<Equipment> getEquipmentByType(Equipment.EquipmentType type) {
        return equipmentRepository.findByType(type);
    }
    
    public List<Equipment> getEquipmentByBrand(String brand) {
        return equipmentRepository.findByBrand(brand);
    }
    
    public Optional<Equipment> getEquipmentById(Long id) {
        return equipmentRepository.findById(id);
    }
    
    public List<Equipment> searchEquipment(String keyword) {
        return equipmentRepository.findByNameContaining(keyword);
    }
    
    public Equipment updateEquipment(Long id, Equipment equipmentDetails) {
        Equipment equipment = equipmentRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("器材不存在"));
        
        equipment.setName(equipmentDetails.getName());
        equipment.setType(equipmentDetails.getType());
        equipment.setBrand(equipmentDetails.getBrand());
        equipment.setDescription(equipmentDetails.getDescription());
        equipment.setPrice(equipmentDetails.getPrice());
        equipment.setImageUrl(equipmentDetails.getImageUrl());
        equipment.setSpecifications(equipmentDetails.getSpecifications());
        
        return equipmentRepository.save(equipment);
    }
}