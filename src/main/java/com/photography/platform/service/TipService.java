package com.photography.platform.service;

import com.photography.platform.model.Tip;
import com.photography.platform.model.User;
import com.photography.platform.repository.TipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TipService {

    @Autowired
    private TipRepository tipRepository;

    public Tip createTip(User author, Tip tip) {
        tip.setAuthor(author);
        tip.setReadCount(0);
        tip.setLikeCount(0);
        return tipRepository.save(tip);
    }
    
    public List<Tip> getRecentTips() {
        return tipRepository.findTop10ByOrderByCreatedAtDesc();
    }
    
    public List<Tip> getPopularTips() {
        return tipRepository.findTop10ByOrderByReadCountDesc();
    }
    
    public Optional<Tip> getTipById(Long id) {
        return tipRepository.findById(id);
    }
    
    public List<Tip> searchTips(String keyword) {
        return tipRepository.findByTitleContaining(keyword);
    }
    
    public List<Tip> getUserTips(Long userId) {
        return tipRepository.findByAuthorId(userId);
    }
    
    @Transactional
    public void incrementReadCount(Long tipId) {
        Tip tip = tipRepository.findById(tipId)
            .orElseThrow(() -> new IllegalArgumentException("技巧文章不存在"));
        tip.setReadCount(tip.getReadCount() + 1);
        tipRepository.save(tip);
    }
}