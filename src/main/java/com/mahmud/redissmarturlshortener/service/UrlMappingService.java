package com.mahmud.redissmarturlshortener.service;

import com.mahmud.redissmarturlshortener.dto.CreateShortUrlRequestDto;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlResponseDto;

public interface UrlMappingService {
    CreateShortUrlResponseDto createShortUrl(CreateShortUrlRequestDto requestDto);
}
