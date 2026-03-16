package com.example.wikiscrapper;

import com.example.wikiscrapper.domain.WikiPage;
import com.example.wikiscrapper.domain.WikiPageNotFoundException;
import com.example.wikiscrapper.domain.WikiPageReader;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Profile("json")
public class JsonWikiPageReader implements WikiPageReader {

    private final ClasspathWikiResourceResolver resourceResolver;
    private final ObjectMapper objectMapper;

    public JsonWikiPageReader(ClasspathWikiResourceResolver resourceResolver, ObjectMapper objectMapper) {
        this.resourceResolver = resourceResolver;
        this.objectMapper = objectMapper;
    }

    @Override
    public WikiPage read(String url) {
        Resource resource = resourceResolver.resolve("wiki/json", url + ".json");
        if (!resource.exists()) {
            throw new WikiPageNotFoundException("Wiki page not found: " + url);
        }

        try {
            JsonWikiPage jsonWikiPage = objectMapper.readValue(resource.getInputStream(), JsonWikiPage.class);
            return new WikiPage(jsonWikiPage.url(), jsonWikiPage.title(), jsonWikiPage.content(), jsonWikiPage.links());
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read wiki page: " + url, exception);
        }
    }

    private record JsonWikiPage(String url, String title, String content, java.util.List<String> links) {
    }
}
