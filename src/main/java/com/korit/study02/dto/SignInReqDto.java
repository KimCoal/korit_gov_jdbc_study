package com.korit.study02.dto;

import com.korit.study02.entity.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignInReqDto {
    private String username;
    private String password;

    public User toEntity() {
        return User.builder()
                .username(username)
                .password(password)
                .build();
    }
}
