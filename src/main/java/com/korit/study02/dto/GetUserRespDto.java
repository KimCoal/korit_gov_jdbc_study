package com.korit.study02.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
public class GetUserRespDto {
    private Integer userId;
    private String username;
    private String email;
    private LocalDateTime createDt;
}
