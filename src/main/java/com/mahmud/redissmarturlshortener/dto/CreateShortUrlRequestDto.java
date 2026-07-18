package com.mahmud.redissmarturlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateShortUrlRequestDto {

    @NotBlank(message = "must not be blank")
    @Size(max = 2048, message = "must not exceed 2048 characters")
    @URL(message = "must be a valid URL")
    private String originalUrl;
}
