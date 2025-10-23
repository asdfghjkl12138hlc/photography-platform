package com.photography.platform.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class PostCreateDTO {

    @NotBlank(message = "内容不能为空")
    private String content;
    
    private List<String> imageUrls;
    
    private List<String> tags;
    
    private Long relatedPhotoId;
    
    private Long relatedTipId;
    
    // 显式的getter/setter方法
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public List<String> getImageUrls() {
        return imageUrls;
    }
    
    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }
    
    public List<String> getTags() {
        return tags;
    }
    
    public void setTags(List<String> tags) {
        this.tags = tags;
    }
    
    public Long getRelatedPhotoId() {
        return relatedPhotoId;
    }
    
    public void setRelatedPhotoId(Long relatedPhotoId) {
        this.relatedPhotoId = relatedPhotoId;
    }
    
    public Long getRelatedTipId() {
        return relatedTipId;
    }
    
    public void setRelatedTipId(Long relatedTipId) {
        this.relatedTipId = relatedTipId;
    }
}