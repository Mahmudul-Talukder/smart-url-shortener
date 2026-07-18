package com.mahmud.redissmarturlshortener.service.impl;

import com.mahmud.redissmarturlshortener.config.AppProperties;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlRequestDto;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlResponseDto;
import com.mahmud.redissmarturlshortener.entity.UrlMappingEntity;
import com.mahmud.redissmarturlshortener.repository.UrlMappingRepository;
import com.mahmud.redissmarturlshortener.service.UrlMappingService;
import com.mahmud.redissmarturlshortener.service.generator.ShortCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UrlMappingServiceImpl implements UrlMappingService {

    private final UrlMappingRepository urlMappingRepository;
    private final ShortCodeGenerator shortCodeGenerator;
    private final AppProperties appProperties;

    @Override
    public CreateShortUrlResponseDto createShortUrl(CreateShortUrlRequestDto createShortUrlRequestDto) {
        String shortCode = generateUniqueShortCode();
        UrlMappingEntity urlMapping = buildUrlMapping(createShortUrlRequestDto, shortCode);
        urlMappingRepository.save(urlMapping);
        return buildResponse(shortCode);
    }

    @Override
    public Optional<String> resolveOriginalUrl(String shortCode) {
        return urlMappingRepository.findByShortCode(shortCode)
                .map(UrlMappingEntity::getOriginalUrl);
    }

    private String generateUniqueShortCode() {
        String shortCode;
        do {
            shortCode = shortCodeGenerator.generate();
        } while (urlMappingRepository.findByShortCode(shortCode).isPresent());
        return shortCode;
    }

    private UrlMappingEntity buildUrlMapping(CreateShortUrlRequestDto requestDto, String shortCode) {
        return UrlMappingEntity.builder()
                .originalUrl(requestDto.getOriginalUrl())
                .shortCode(shortCode)
                .build();
    }

    private CreateShortUrlResponseDto buildResponse(String shortCode) {
        return CreateShortUrlResponseDto.builder()
                .shortUrl(appProperties.getBaseUrl() + "/r/" + shortCode)
                .build();
    }
}
