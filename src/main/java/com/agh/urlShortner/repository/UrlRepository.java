package com.agh.urlShortner.repository;

import com.agh.urlShortner.entity.ShortUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepository extends JpaRepository<ShortUrl,Long> {

     ShortUrl findByShortUrl(String shortUrl);
}
