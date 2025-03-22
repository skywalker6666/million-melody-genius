package com.lyricgame.backend.lyricgame_api.repository;

import com.lyricgame.backend.lyricgame_api.model.Songs;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;
import java.util.Optional;

/**
 * @author alan9
 **/
public interface SongRepository extends ListCrudRepository<Songs, Long> {

    List<Songs> findAll();

    Optional<Songs> findById(Long id);

    Songs save(Songs songs);
}