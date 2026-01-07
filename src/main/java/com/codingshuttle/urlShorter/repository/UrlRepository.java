package com.codingshuttle.urlShorter.repository;

import com.codingshuttle.urlShorter.DTO.ResponseUrlsDTO;
import com.codingshuttle.urlShorter.entity.Urls;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlRepository extends JpaRepository<Urls,Long> {
   Urls findByShortCode(String shortCode);

    Boolean deleteByShortCode(String shortCode);
}
