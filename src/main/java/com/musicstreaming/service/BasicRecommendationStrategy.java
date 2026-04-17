package com.musicstreaming.service;

import com.musicstreaming.model.Song;
import com.musicstreaming.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class BasicRecommendationStrategy implements RecommendationStrategy {

    @Autowired
    private SongRepository songRepository;

    @Override
    public List<Song> recommend(Long userId) {
        // Simple recommendation: return all songs
        return songRepository.findAll();
    }
}