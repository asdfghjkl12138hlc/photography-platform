package com.photography.platform.service;

import com.photography.platform.model.Photo;
import com.photography.platform.model.Tag;
import com.photography.platform.model.User;
import com.photography.platform.dto.PhotoUploadDTO;
import com.photography.platform.repository.PhotoRepository;
import com.photography.platform.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PhotoService {

    @Autowired
    private PhotoRepository photoRepository;
    
    @Autowired
    private TagRepository tagRepository;

    @Transactional
    public Photo uploadPhoto(User user, PhotoUploadDTO uploadDTO, String imageUrl) {
        Photo photo = new Photo();
        photo.setTitle(uploadDTO.getTitle());
        photo.setDescription(uploadDTO.getDescription());
        photo.setUrl(imageUrl);
        photo.setCameraInfo(uploadDTO.getCameraInfo());
        photo.setLocation(uploadDTO.getLocation());
        photo.setLicenseType(uploadDTO.getLicenseType());
        photo.setAuthor(user);
        photo.setLikesCount(0);
        photo.setViewsCount(0);
        
        // 处理标签
        if (uploadDTO.getTags() != null && !uploadDTO.getTags().isEmpty()) {
            List<Tag> tags = new ArrayList<>();
            for (String tagName : uploadDTO.getTags()) {
                Tag tag = tagRepository.findByName(tagName)
                    .orElseGet(() -> {
                        Tag newTag = new Tag();
                        newTag.setName(tagName);
                        newTag.setUsageCount(0);
                        return tagRepository.save(newTag);
                    });
                tag.setUsageCount(tag.getUsageCount() + 1);
                tags.add(tag);
            }
            photo.setTags(tags);
        }
        
        return photoRepository.save(photo);
    }
    
    public List<Photo> getRecentPhotos(int limit) {
        return photoRepository.findRecentPhotos();
    }
    
    public List<Photo> getFeaturedPhotos() {
        return photoRepository.findFeaturedPhotos();
    }
    
    public Optional<Photo> getPhotoById(Long id) {
        return photoRepository.findById(id);
    }
    
    public List<Photo> getUserPhotos(Long userId) {
        return photoRepository.findByAuthorId(userId);
    }
    
    public List<Photo> searchPhotos(String keyword) {
        return photoRepository.searchPhotos(keyword);
    }
    
    @Transactional
    public void deletePhoto(Long photoId, User user) {
        Photo photo = photoRepository.findPhotoByIdAndAuthor(photoId, user)
            .orElseThrow(() -> new IllegalArgumentException("照片不存在或无权限删除"));
        
        // 减少标签使用计数
        for (Tag tag : photo.getTags()) {
            tag.setUsageCount(tag.getUsageCount() - 1);
        }
        
        photoRepository.delete(photo);
    }
    
    @Transactional
    public void incrementViews(Long photoId) {
        photoRepository.findById(photoId).ifPresent(photo -> {
            photo.setViewsCount(photo.getViewsCount() + 1);
            photoRepository.save(photo);
        });
    }
    
    public List<Photo> findPhotosByTag(String tagName) {
        return photoRepository.findPhotosByTag(tagName);
    }
    
    public Optional<Photo> findPhotoByIdAndAuthor(Long id, User author) {
        return photoRepository.findPhotoByIdAndAuthor(id, author);
    }
}