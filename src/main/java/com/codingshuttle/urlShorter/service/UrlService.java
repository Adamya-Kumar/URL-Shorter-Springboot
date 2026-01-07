package com.codingshuttle.urlShorter.service;

import com.codingshuttle.urlShorter.DTO.ResponseUrlsDTO;
import com.codingshuttle.urlShorter.entity.Urls;
import com.codingshuttle.urlShorter.repository.UrlRepository;
import com.codingshuttle.urlShorter.utils.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepository urlRepository;
    private final ModelMapper modelMapper;
    @Value("${app.base-url}")
    private String BASE_URL;

    @Transactional
    public ResponseUrlsDTO shorter(String url){
       Urls createUrls = new Urls();
       createUrls.setOriginalUrl(url);
        Urls savedUrls=urlRepository.save(createUrls);
        String shortCode=Base62Encoder.encoder(savedUrls.getId());
        shortCode = shortCode + UUID.randomUUID().toString().substring(0, 8);
        savedUrls.setShortCode(shortCode);
        savedUrls=urlRepository.save(savedUrls);
        ResponseUrlsDTO responseUrlsDTO =modelMapper.map(savedUrls, ResponseUrlsDTO.class);
        responseUrlsDTO.setShortenUrl(BASE_URL+responseUrlsDTO.getShortCode());
        return responseUrlsDTO;
    }


    public String getOriginalUrl(String shortCode) {
        Urls urls = urlRepository.findByShortCode(shortCode);
        return urls.getOriginalUrl();
    }

    public Page<ResponseUrlsDTO> getAllUrlShoter(int page,int size,String sortBy){
        Pageable pageable= PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Urls> urlsList=urlRepository.findAll(pageable);
        return (Page<ResponseUrlsDTO>) urlsList
                .map(url->modelMapper.map(url,ResponseUrlsDTO.class));
    }

    @Transactional
    public Boolean deleteUrlShorter(String shortCode) {
        return urlRepository.deleteByShortCode(shortCode);
    }
}
