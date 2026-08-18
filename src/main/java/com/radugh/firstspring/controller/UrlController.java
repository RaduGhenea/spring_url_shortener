package com.radugh.firstspring.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.radugh.firstspring.controller.dto.ShortenUrlRequest;
import com.radugh.firstspring.controller.dto.UrlResponseDto;
import com.radugh.firstspring.model.UrlMapping;
import com.radugh.firstspring.service.UrlService;

@RestController
@RequestMapping("/api/v1/urls")
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UrlResponseDto> MakeLink(@RequestBody ShortenUrlRequest request)  {
        UrlMapping mapping = service.shortenUrl(request.getUrl());

        String fullShortUlr = ServletUriComponentsBuilder.fromCurrentRequestUri()
            .path("/{shortCode}")
            .buildAndExpand(mapping.getShortCode())
            .toUriString();

        UrlResponseDto response = new UrlResponseDto(
            mapping.getShortCode(),
            mapping.getOriginalUrl(),
            fullShortUlr
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        String destinaiton = service.originalUrl(shortCode);

        if(!destinaiton.startsWith("http://") && !destinaiton.startsWith("https://")) {
            destinaiton = destinaiton + "https://";
        }

        return ResponseEntity.status(HttpStatus.FOUND)
            .location(URI.create(destinaiton))
            .build();
    }
}