package com.example.wikiscrapper.domain;

public class WikiPageNotFoundException extends RuntimeException {

    public WikiPageNotFoundException(String message) {
        super(message);
    }
}
