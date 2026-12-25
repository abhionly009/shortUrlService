package com.agh.urlShortner.entity;

import jakarta.persistence.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Table(name = "ShortUrls", uniqueConstraints= @UniqueConstraint(columnNames = {"shortUrl"}))
public class ShortUrl {

    @Id
    @GeneratedValue(  strategy = GenerationType.AUTO)
    private Long id;


    private String originalUrl;

    private String shortUrl;

    private LocalDateTime createdAt;

    private BigInteger clickCount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public BigInteger getClickCount() {
        return clickCount;
    }

    public void setClickCount(BigInteger clickCount) {
        this.clickCount = clickCount;
    }

    public ShortUrl() {
    }
}
