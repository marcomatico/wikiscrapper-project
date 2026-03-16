package com.example.wikiscrapper;

import com.example.wikiscrapper.domain.WikiPage;
import com.example.wikiscrapper.domain.WikiPageNotFoundException;
import com.example.wikiscrapper.domain.WikiPageReader;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@Profile("html")
public class HtmlWikiPageReader implements WikiPageReader {

    private final ClasspathWikiResourceResolver resourceResolver;

    public HtmlWikiPageReader(ClasspathWikiResourceResolver resourceResolver) {
        this.resourceResolver = resourceResolver;
    }

    @Override
    public WikiPage read(String url) {
        Resource resource = resourceResolver.resolve("wiki/html", url + ".html");
        if (!resource.exists()) {
            throw new WikiPageNotFoundException("Wiki page not found: " + url);
        }

        try (InputStream inputStream = resource.getInputStream()) {
            Document document = Jsoup.parse(inputStream, StandardCharsets.UTF_8.name(), url);
            String title = document.selectFirst("h1") != null ? document.selectFirst("h1").text() : url;
            String content = document.selectFirst("div.content") != null
                ? document.selectFirst("div.content").text()
                : document.body().text();
            List<String> links = document.select("div.links a[href]")
                .stream()
                .map(element -> element.attr("href"))
                .toList();
            return new WikiPage(url, title, content, links);
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read wiki page: " + url, exception);
        }
    }
}
