package com.radugh.firstspring.controller.dto;

public class ShortenUrlRequest {

    private String url;
    public ShortenUrlRequest() {}
    public ShortenUrlRequest(String url) { this.url = url; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}