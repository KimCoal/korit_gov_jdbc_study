package com.korit.study03.dto;

import com.korit.study03.entity.BoradEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardReqDto {
    private String boardTitle;
    private String content;
    private String username;

    public BoradEntity toEntity() {
        return BoradEntity.builder()
                .boardTitle(boardTitle)
                .content(content)
                .username(username)
                .build();
    }
}
