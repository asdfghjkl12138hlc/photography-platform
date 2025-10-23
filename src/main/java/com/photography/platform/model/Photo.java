package com.photography.platform.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "photos")
public class Photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String imageUrl;

    private String thumbnailUrl;
    private String cameraModel;
    private String lensModel;
    private String aperture;
    private String shutterSpeed;
    private String iso;
    private String focalLength;
    private String location;
    
    // 添加用于与Service层匹配的字段
    private String url;
    private String cameraInfo;
    private String licenseType;

    @Column(nullable = false)
    private Integer likes = 0;

    @Column(nullable = false)
    private Integer views = 0;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;

    // 关联关系
    @ManyToMany
    @JoinTable(
        name = "photo_tags",
        joinColumns = @JoinColumn(name = "photo_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> tags;

    @OneToMany(mappedBy = "photo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments;

    @PrePersist
    protected void onCreate() {
        createdAt = new Date();
        updatedAt = new Date();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = new Date();
    }
    
    // 添加与Service层匹配的方法别名
    public void setLikesCount(int likes) {
        this.likes = likes;
    }
    
    public int getLikesCount() {
        return this.likes;
    }
    
    public void setViewsCount(int views) {
        this.views = views;
    }
    
    public int getViewsCount() {
        return this.views;
    }
    
    // 显式的getter/setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Integer getLikes() {
        return likes;
    }
    
    public void setLikes(Integer likes) {
        this.likes = likes;
    }
    
    public Integer getViews() {
        return views;
    }
    
    public void setViews(Integer views) {
        this.views = views;
    }
    
    public User getAuthor() {
        return author;
    }
    
    public void setAuthor(User author) {
        this.author = author;
    }
    
    public List<Tag> getTags() {
        return tags;
    }
    
    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }
    
    public List<Comment> getComments() {
        return comments;
    }
    
    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    public Date getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // 添加缺少的getter/setter方法
    public String getUrl() {
        return url;
    }
    
    public void setUrl(String url) {
        this.url = url;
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
    
    public String getThumbnailUrl() {
        return thumbnailUrl;
    }
    
    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }
    
    public String getCameraModel() {
        return cameraModel;
    }
    
    public void setCameraModel(String cameraModel) {
        this.cameraModel = cameraModel;
    }
    
    public String getLensModel() {
        return lensModel;
    }
    
    public void setLensModel(String lensModel) {
        this.lensModel = lensModel;
    }
    
    public String getAperture() {
        return aperture;
    }
    
    public void setAperture(String aperture) {
        this.aperture = aperture;
    }
    
    public String getShutterSpeed() {
        return shutterSpeed;
    }
    
    public void setShutterSpeed(String shutterSpeed) {
        this.shutterSpeed = shutterSpeed;
    }
    
    public String getIso() {
        return iso;
    }
    
    public void setIso(String iso) {
        this.iso = iso;
    }
    
    public String getFocalLength() {
        return focalLength;
    }
    
    public void setFocalLength(String focalLength) {
        this.focalLength = focalLength;
    }
}