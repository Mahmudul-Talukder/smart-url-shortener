package com.mahmud.redissmarturlshortener.controller;

import com.mahmud.redissmarturlshortener.exception.ResourceNotFoundException;
import com.mahmud.redissmarturlshortener.service.UrlMappingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UrlRedirectController {

    private final UrlMappingService urlMappingService;

    @GetMapping("/r/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        String originalUrl = urlMappingService.resolveOriginalUrl(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Short URL not found: " + shortCode));

        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, originalUrl)
                .build();
    }
}
