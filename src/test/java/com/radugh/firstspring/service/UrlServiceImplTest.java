package com.radugh.firstspring.service;

import com.radugh.firstspring.repository.*;
import com.radugh.firstspring.service.strategy.*;
import com.radugh.firstspring.model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UrlServiceImplTest {

    @Mock
    private UrlMappingRepository repository;

    @Mock
    private UrlEncoderStrategy encoder;

    private UrlServiceImpl urlService;

    @BeforeEach
    void setUp() {
        urlService = new UrlServiceImpl(repository, encoder);
    }

    @Test
    void shortenUrl_ShouldSaveAndReturnMappingWithShortCode() {
        String originalUrl = "https://www.youtube.com";
        UrlMapping mapping = new UrlMapping(originalUrl);
        mapping.setId(1L);

        when(repository.save(any(UrlMapping.class))).thenReturn(mapping);
        when(encoder.encode(1L)).thenReturn("b");

        UrlMapping result = urlService.shortenUrl(originalUrl);

        assertNotNull(result);
        assertEquals("b", result.getShortCode());
        verify(repository, times(2)).save(any(UrlMapping.class));
    }

    @Test
    void originalUrl_WhenCodeExists_ShouldReturnUrl() {
        String originalUrl = "https://www.youtube.com";
        UrlMapping mapping = new UrlMapping(originalUrl);
        mapping.setShortCode("b");

        when(repository.findByShortCode("b")).thenReturn(Optional.of(mapping));

        String result = urlService.originalUrl("b");

        assertEquals(originalUrl, result);
    }
}