package com.mahmud.redissmarturlshortener.service;

import com.mahmud.redissmarturlshortener.dto.CreateShortUrlRequestDto;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlResponseDto;

import java.util.Optional;

public interface UrlMappingService {
    CreateShortUrlResponseDto createShortUrl(CreateShortUrlRequestDto requestDto);

    Optional<String> resolveOriginalUrl(String shortCode);
}
