package com.photography.platform.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class PhotoUploadDTO {

    @NotBlank(message = "照片标题不能为空")
    private String title;
    
    private String description;
    
    private List<String> tags;
    
    private String cameraInfo;
    
    private String location;
    
    private String licenseType = "ALL_RIGHTS_RESERVED";
    
    // 显式的getter/setter方法
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public List<String> getTags() {
        return tags;
    }
    
    public void setTags(List<String> tags) {
        this.tags = tags;
    }
    
    public String getCameraInfo() {
        return cameraInfo;
    }
    
    public void setCameraInfo(String cameraInfo) {
        this.cameraInfo = cameraInfo;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getLicenseType() {
        return licenseType;
    }
    
    public void setLicenseType(String licenseType) {
        this.licenseType = licenseType;
    }
}