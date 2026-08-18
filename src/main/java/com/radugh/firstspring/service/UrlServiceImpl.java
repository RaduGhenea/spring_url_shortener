package com.radugh.firstspring.service;

import com.radugh.firstspring.model.UrlMapping;
import com.radugh.firstspring.repository.UrlMappingRepository;
import com.radugh.firstspring.service.strategy.UrlEncoderStrategy;

import org.springframework.stereotype.Service;

import com.radugh.firstspring.exception.*;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlMappingRepository repository;
    private final UrlEncoderStrategy encoder;

    public UrlServiceImpl(UrlMappingRepository repository, UrlEncoderStrategy encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public UrlMapping shortenUrl(String originalUrl) {
        UrlMapping mapping = repository.save(new UrlMapping(originalUrl));
        String shortCode = encoder.encode(mapping.getId());
        mapping.setShortCode(shortCode);
        repository.save(mapping);
        return mapping;
    }

    @Override
    public String originalUrl(String shortCode) {
        return repository.findByShortCode(shortCode)
            .map(UrlMapping::getOriginalUrl)
            .orElseThrow(() -> new UrlNotFoundException("Short URL not found"));
    }
}