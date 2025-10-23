package com.photography.platform.service;

import com.photography.platform.model.Post;
import com.photography.platform.model.Tag;
import com.photography.platform.model.User;
import com.photography.platform.dto.PostCreateDTO;
import com.photography.platform.repository.PostRepository;
import com.photography.platform.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private TagRepository tagRepository;

    @Transactional
    public Post createPost(User user, PostCreateDTO createDTO) {
        Post post = new Post();
        post.setContent(createDTO.getContent());
        post.setImageUrls(createDTO.getImageUrls());
        post.setAuthor(user);
        post.setLikesCount(0);
        post.setCommentsCount(0);
        
        // 处理标签
        if (createDTO.getTags() != null && !createDTO.getTags().isEmpty()) {
            List<Tag> tags = new ArrayList<>();
            for (String tagName : createDTO.getTags()) {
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
            post.setTags(tags);
        }
        
        return postRepository.save(post);
    }
    
    public List<Post> getRecentPosts(int limit) {
        return postRepository.findTopPosts();
    }
    
    public List<Post> getUserPosts(Long userId) {
        return postRepository.findByAuthorId(userId);
    }
    
    public List<Post> findPopularPosts(int minLikes) {
        return postRepository.findPopularPosts(minLikes);
    }
    
    @Transactional
    public void likePost(Long postId) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new IllegalArgumentException("动态不存在"));
        post.setLikesCount(post.getLikesCount() + 1);
        postRepository.save(post);
    }
    
    public List<Post> findByTag(String tagName) {
        return postRepository.findPostsByTag(tagName);
    }
}