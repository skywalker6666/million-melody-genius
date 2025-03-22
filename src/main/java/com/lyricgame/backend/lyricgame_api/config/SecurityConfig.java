package com.lyricgame.backend.lyricgame_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @author alan9
 **/
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // 關掉 CSRF（開發 API 可這樣，正式環境建議啟用）
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // ⬅️ 放行登入、註冊等 API
                        .requestMatchers("/api/songs/**").permitAll()
                        .anyRequest().authenticated() // 其他需要認證
                )
                .httpBasic(); // 或你想用 JWT 也可以改這邊

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
