package br.com.ricvon.imageliteapi.application.users;

import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;

@Component
public class UserMapper {

    @PostMapping 
    public User mapToUser(UserDTO dto) {
        return User.builder()
                .email(dto.getEmail())
                .name(dto.getName())
                .password(dto.getPassword()).build();
    }
}
