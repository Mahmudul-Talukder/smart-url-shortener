package com.mahmud.redissmarturlshortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class RedisSmartUrlShortenerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisSmartUrlShortenerApplication.class, args);
    }

}
