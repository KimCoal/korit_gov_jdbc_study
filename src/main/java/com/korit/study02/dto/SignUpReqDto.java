package com.korit.study02.dto;

import com.korit.study02.util.PasswordEncoder;
import com.korit.study02.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpReqDto {
    private String username;
    private String password;
    private String email;


    public User toEntity() {
        return User.builder()
                .username(username)
                .password(PasswordEncoder.encode(password))
                .email(email)
                .build();
    }
}
