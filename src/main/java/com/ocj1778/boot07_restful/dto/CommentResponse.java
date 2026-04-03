package com.ocj1778.boot07_restful.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String content;
    private Long articleId;
    private LocalDateTime created;
    private LocalDateTime updated;

    private Long memberId;
    private String name;
}
