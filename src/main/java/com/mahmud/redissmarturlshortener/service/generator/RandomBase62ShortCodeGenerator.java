package com.mahmud.redissmarturlshortener.service.generator;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class RandomBase62ShortCodeGenerator implements ShortCodeGenerator {

    private static final String BASE62_ALPHABET =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final int DEFAULT_SHORT_CODE_LENGTH = 6;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Override
    public String generate() {

        StringBuilder shortCode = new StringBuilder(DEFAULT_SHORT_CODE_LENGTH);

        for (int i = 0; i < DEFAULT_SHORT_CODE_LENGTH; i++) {
            int index = SECURE_RANDOM.nextInt(BASE62_ALPHABET.length());
            shortCode.append(BASE62_ALPHABET.charAt(index));
        }

        return shortCode.toString();
    }
}
