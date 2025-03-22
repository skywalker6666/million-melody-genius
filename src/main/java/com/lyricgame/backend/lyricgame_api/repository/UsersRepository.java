package com.lyricgame.backend.lyricgame_api.repository;

import com.lyricgame.backend.lyricgame_api.model.Users;
import org.springframework.data.repository.ListCrudRepository;

/**
 * @author alan9
 **/
public interface UsersRepository extends ListCrudRepository<Users, Long> {

    Users findByUsername(String username);
}
