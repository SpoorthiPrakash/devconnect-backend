package com.project.devconnect.dto.comment;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class CommentResponse {

    private Long id;

    private String content;

    private Long userId;

    private String authorName;

    private Long postId;

    private LocalDateTime createdAt;
}