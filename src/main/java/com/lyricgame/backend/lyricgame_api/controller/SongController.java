package com.lyricgame.backend.lyricgame_api.controller;

import com.lyricgame.backend.lyricgame_api.model.Songs;
import com.lyricgame.backend.lyricgame_api.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author alan9
 **/

@RestController
@RequestMapping("/api/songs")
public class SongController {

    @Autowired
    private SongService songService;

    @GetMapping
    public List<Songs> getAllSongs() {
        return songService.getAllSongs();
    }

    @PostMapping
    public ResponseEntity<Songs> addSong(@RequestBody Songs songs) {
        return ResponseEntity.ok(songService.saveSong(songs));
    }
}
