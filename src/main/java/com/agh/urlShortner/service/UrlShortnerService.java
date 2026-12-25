package com.agh.urlShortner.service;

import com.agh.urlShortner.dto.ShortUrlRequestDto;
import com.agh.urlShortner.entity.ShortUrl;
import com.agh.urlShortner.helper.GenerateShortUrl;
import com.agh.urlShortner.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UrlShortnerService {

    @Autowired
    private final UrlRepository urlRepository;


    public UrlShortnerService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }


    public String shortUrl(ShortUrlRequestDto shortUrlRequestDto){
        String generatedUrl = GenerateShortUrl.generate();
        ShortUrl shortUrl = new ShortUrl();

        shortUrl.setOriginalUrl(shortUrlRequestDto.originalUrl());
        shortUrl.setShortUrl(generatedUrl);
        shortUrl.setCreatedAt(LocalDateTime.now());
        ShortUrl save = urlRepository.save(shortUrl);
        if (save!=null){
            return generatedUrl;
        }
        return "Could not generate";

    }

    public String getToOriginalUrl(String shortUrl){

      ShortUrl url =  urlRepository.findByShortUrl(shortUrl);
      return url.getOriginalUrl();
    }
}
