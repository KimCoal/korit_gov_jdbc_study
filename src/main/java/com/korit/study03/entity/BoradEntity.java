package com.korit.study03.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoradEntity {
    private Integer boardId;
    private String boardTitle;
    private String content;
    private String username;
    private LocalDateTime createDt;
}
