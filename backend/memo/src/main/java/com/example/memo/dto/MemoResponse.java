package com.example.memo.dto;

import java.time.LocalDateTime;

import com.example.memo.entity.Memo;

public record MemoResponse(
    Long id,
    String title,
    String content,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public static MemoResponse from(Memo memo) {
        return new MemoResponse(
            memo.getId(),
            memo.getTitle(),
            memo.getContent(),
            memo.getCreatedAt(),
            memo.getUpdatedAt()
        );
    }
}
