package com.lyricgame.backend.lyricgame_api.service;

import com.lyricgame.backend.lyricgame_api.model.Songs;
import com.lyricgame.backend.lyricgame_api.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author alan9
 **/
@Service
public class SongService {

    @Autowired
    private SongRepository songRepository;

    public List<Songs> getAllSongs() {
        return songRepository.findAll();
    }

    public Songs saveSong(Songs songs) {
        return songRepository.save(songs);
    }
}