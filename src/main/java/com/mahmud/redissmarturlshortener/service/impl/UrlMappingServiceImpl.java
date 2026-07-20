package com.mahmud.redissmarturlshortener.service.impl;

import com.mahmud.redissmarturlshortener.config.AppProperties;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlRequestDto;
import com.mahmud.redissmarturlshortener.dto.CreateShortUrlResponseDto;
import com.mahmud.redissmarturlshortener.entity.UrlMappingEntity;
import com.mahmud.redissmarturlshortener.repository.UrlMappingRepository;
import com.mahmud.redissmarturlshortener.service.UrlMappingService;
import com.mahmud.redissmarturlshortener.service.generator.ShortCodeGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UrlMappingServiceImpl implements UrlMappingService {

    private static final String URL_CACHE_KEY_PREFIX = "url:";

    private final UrlMappingRepository urlMappingRepository;
    private final RedisTemplate<String, String> redisTemplate;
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
        String cacheKey = buildCacheKey(shortCode);

        Optional<String> cachedUrl = getCachedUrl(cacheKey);
        if (cachedUrl.isPresent()) {
            log.info("Cache HIT for shortCode={}", shortCode);
            return cachedUrl;
        }

        log.info("Cache MISS for shortCode={}", shortCode);

        Optional<String> originalUrl = urlMappingRepository.findByShortCode(shortCode)
                .map(UrlMappingEntity::getOriginalUrl);
        originalUrl.ifPresent(url -> {
            log.info("Caching shortCode={} into Redis", shortCode);
            cacheUrl(cacheKey, url);
        });
        return originalUrl;
    }

    private String buildCacheKey(String shortCode) {
        return URL_CACHE_KEY_PREFIX + shortCode;
    }

    private Optional<String> getCachedUrl(String cacheKey) {
        return Optional.ofNullable(redisTemplate.opsForValue().get(cacheKey));
    }

    private void cacheUrl(String cacheKey, String originalUrl) {
        redisTemplate.opsForValue().set(cacheKey, originalUrl, appProperties.getTtl());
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
