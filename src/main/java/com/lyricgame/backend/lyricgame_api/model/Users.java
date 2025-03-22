package com.lyricgame.backend.lyricgame_api.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * @author alan9
 **/
@Entity
@Data
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
}


