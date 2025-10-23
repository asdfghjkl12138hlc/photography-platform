package com.photography.platform.controller;

import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.model.Equipment;
import com.photography.platform.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @PostMapping
    public ResponseEntity<?> createEquipment(@RequestBody Equipment equipment) {
        try {
            Equipment createdEquipment = equipmentService.createEquipment(equipment);
            return ResponseEntity.ok(ResponseDTO.success(createdEquipment, "创建成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @GetMapping("/top-rated")
    public ResponseEntity<?> getTopRatedEquipment() {
        List<Equipment> equipmentList = equipmentService.getTopRatedEquipment();
        return ResponseEntity.ok(ResponseDTO.success(equipmentList));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<?> getEquipmentByType(@PathVariable Equipment.EquipmentType type) {
        List<Equipment> equipmentList = equipmentService.getEquipmentByType(type);
        return ResponseEntity.ok(ResponseDTO.success(equipmentList));
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<?> getEquipmentByBrand(@PathVariable String brand) {
        List<Equipment> equipmentList = equipmentService.getEquipmentByBrand(brand);
        return ResponseEntity.ok(ResponseDTO.success(equipmentList));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEquipmentById(@PathVariable Long id) {
        return equipmentService.getEquipmentById(id)
            .map(equipment -> ResponseEntity.ok(ResponseDTO.success(equipment)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchEquipment(@RequestParam String keyword) {
        List<Equipment> equipmentList = equipmentService.searchEquipment(keyword);
        return ResponseEntity.ok(ResponseDTO.success(equipmentList));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEquipment(@PathVariable Long id, @RequestBody Equipment equipmentDetails) {
        try {
            Equipment updatedEquipment = equipmentService.updateEquipment(id, equipmentDetails);
            return ResponseEntity.ok(ResponseDTO.success(updatedEquipment, "更新成功"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
}