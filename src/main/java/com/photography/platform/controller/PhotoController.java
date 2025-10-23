package com.photography.platform.controller;

import com.photography.platform.dto.PhotoUploadDTO;
import com.photography.platform.dto.ResponseDTO;
import com.photography.platform.model.Photo;
import com.photography.platform.model.User;
import com.photography.platform.repository.UserRepository;
import com.photography.platform.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/photos")
public class PhotoController {

    @Autowired
    private PhotoService photoService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> uploadPhoto(
            Authentication authentication,
            @RequestParam("file") MultipartFile file,
            @Valid PhotoUploadDTO uploadDTO) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // 这里简化处理，实际应该保存文件到存储服务
            String imageUrl = "/uploads/" + file.getOriginalFilename();
            
            Photo photo = photoService.uploadPhoto(user, uploadDTO, imageUrl);
            return ResponseEntity.ok(ResponseDTO.success(photo, "上传成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }

    @GetMapping("/recent")
    public ResponseEntity<?> getRecentPhotos() {
        List<Photo> photos = photoService.getRecentPhotos(10);
        return ResponseEntity.ok(ResponseDTO.success(photos));
    }

    @GetMapping("/featured")
    public ResponseEntity<?> getFeaturedPhotos() {
        List<Photo> photos = photoService.getFeaturedPhotos();
        return ResponseEntity.ok(ResponseDTO.success(photos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPhotoById(@PathVariable Long id) {
        return photoService.getPhotoById(id)
            .map(photo -> {
                photoService.incrementViews(id);
                return ResponseEntity.ok(ResponseDTO.success(photo));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserPhotos(@PathVariable Long userId) {
        List<Photo> photos = photoService.getUserPhotos(userId);
        return ResponseEntity.ok(ResponseDTO.success(photos));
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchPhotos(@RequestParam String keyword) {
        List<Photo> photos = photoService.searchPhotos(keyword);
        return ResponseEntity.ok(ResponseDTO.success(photos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePhoto(@PathVariable Long id, Authentication authentication) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            photoService.deletePhoto(id, user);
            return ResponseEntity.ok(ResponseDTO.success(null, "删除成功"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.error(e.getMessage()));
        }
    }
}