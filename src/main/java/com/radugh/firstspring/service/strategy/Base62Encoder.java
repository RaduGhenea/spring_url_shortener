package com.radugh.firstspring.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class Base62Encoder implements UrlEncoderStrategy {

    private final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final int BASE = ALPHABET.length();

    @Override
    public String encode(Long id) {
        if(id==0) return String.valueOf(ALPHABET.charAt(0));

        StringBuilder sb = new StringBuilder();
        while(id > 0) {
            Long remainder = id % BASE;
            sb.append(remainder);
            id /= BASE;
        }
        return sb.reverse().toString();
    }
}