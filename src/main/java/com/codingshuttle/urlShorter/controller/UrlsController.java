package com.codingshuttle.urlShorter.controller;

import com.codingshuttle.urlShorter.DTO.ResponseUrlsDTO;
import com.codingshuttle.urlShorter.advice.ApiResponse;
import com.codingshuttle.urlShorter.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/url")
@RequiredArgsConstructor
public class UrlsController {
    private final UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<ApiResponse<ResponseUrlsDTO>> createUrlShorter(@RequestParam("url") String url){
       ResponseUrlsDTO responseUrlsDTO= urlService.shorter(url);
        return ResponseEntity.ok(new ApiResponse<>(responseUrlsDTO));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        // 1. Fetch the original URL from the database
        String originalUrl = urlService.getOriginalUrl(shortCode);

        // 2. If the URL exists, redirect the user
        if (originalUrl != null) {
            return ResponseEntity.status(HttpStatus.FOUND) // 302 Redirect
                    .location(URI.create(originalUrl))
                    .build();
        }

        // 3. If not found, return 404
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public Page<ResponseUrlsDTO> getAllUrls(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return urlService.getAllUrlShoter(page,size,sortBy);
    }

    @DeleteMapping("/{shortCode}")
    public ResponseEntity<ApiResponse<Boolean>> deleteUrlShorter(@PathVariable String shortCode){
        return ResponseEntity.ok(new ApiResponse<>( urlService.deleteUrlShorter(shortCode)));

    }
}
