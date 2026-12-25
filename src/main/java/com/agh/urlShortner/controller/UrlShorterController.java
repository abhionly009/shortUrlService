package com.agh.urlShortner.controller;

import com.agh.urlShortner.dto.ShortUrlRequestDto;
import com.agh.urlShortner.service.UrlShortnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;


@RestController
@RequestMapping("/api")
public class UrlShorterController {

    private final UrlShortnerService urlShortnerService;

    public UrlShorterController(UrlShortnerService urlShortnerService) {
        this.urlShortnerService = urlShortnerService;
    }

    @PostMapping("/urls")
    public String shortUrl(@RequestBody ShortUrlRequestDto originalUrl){

        return urlShortnerService.shortUrl(originalUrl);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl){

      String originalUrl = urlShortnerService.getToOriginalUrl(shortUrl);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

}
