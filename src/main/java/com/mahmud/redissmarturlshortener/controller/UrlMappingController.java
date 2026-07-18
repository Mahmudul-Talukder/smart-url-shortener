package com.mahmud.redissmarturlshortener.controller;

import com.mahmud.redissmarturlshortener.dto.CreateShortUrlRequestDto;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlResponseDto;
import com.mahmud.redissmarturlshortener.service.UrlMappingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/short-urls")
@RequiredArgsConstructor
public class UrlMappingController {

    private final UrlMappingService urlMappingService;

    @PostMapping
    public ResponseEntity<CreateShortUrlResponseDto> createShortUrl(
        @Valid @RequestBody CreateShortUrlRequestDto request) {

        CreateShortUrlResponseDto response =
            urlMappingService.createShortUrl(request);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(response);
    }
}
