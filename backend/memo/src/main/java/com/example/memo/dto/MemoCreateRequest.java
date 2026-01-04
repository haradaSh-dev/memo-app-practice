package com.example.memo.dto;

import jakarta.validation.constraints.NotBlank;

public record MemoCreateRequest(
    @NotBlank String title,
    @NotBlank String content
) {}

