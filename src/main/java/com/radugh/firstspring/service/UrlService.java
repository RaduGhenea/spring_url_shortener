package com.radugh.firstspring.service;

import com.radugh.firstspring.model.*;

public interface UrlService {

    UrlMapping shortenUrl(String originalUrl);
    String originalUrl(String shortCode);
}