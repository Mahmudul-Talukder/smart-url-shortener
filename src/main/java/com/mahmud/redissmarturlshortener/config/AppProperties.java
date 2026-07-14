package com.mahmud.redissmarturlshortener.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.url-shortener")
@Getter
@Setter
public class AppProperties {

    private String baseUrl;
}
