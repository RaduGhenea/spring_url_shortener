package com.radugh.firstspring.controller.dto;

public record UrlResponseDto(
    String shortCode,
    String originalUrl,
    String shortUrl
) {}