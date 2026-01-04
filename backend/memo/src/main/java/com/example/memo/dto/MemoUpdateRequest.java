package com.example.memo.dto;

import jakarta.validation.constraints.NotBlank;

public record MemoUpdateRequest(
    @NotBlank String title,
    @NotBlank String content
) {}
