package com.codingshuttle.urlShorter.DTO;

import lombok.Data;

import java.time.Instant;

@Data
public class ResponseUrlsDTO {
    private Long id;
    private String shortCode;
    private String originalUrl;
    private Instant createdAt;
    private String shortenUrl;
}
