package com.example.wikiscrapper.domain;

import java.util.List;
import java.util.Objects;

public final class WikiPage {

    private final String url;
    private final String title;
    private final String content;
    private final List<String> links;

    public WikiPage(String url, String title, String content, List<String> links) {
        this.url = Objects.requireNonNull(url, "url must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.content = Objects.requireNonNull(content, "content must not be null");
        this.links = List.copyOf(Objects.requireNonNull(links, "links must not be null"));
    }

    public String getUrl() {
        return url;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public List<String> getLinks() {
        return links;
    }
}
