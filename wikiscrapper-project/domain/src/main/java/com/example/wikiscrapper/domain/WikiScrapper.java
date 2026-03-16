package com.example.wikiscrapper.domain;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

public class WikiScrapper {

    private final WikiPageReader wikiPageReader;
    private final WikiPageRepository wikiPageRepository;

    public WikiScrapper(WikiPageReader wikiPageReader, WikiPageRepository wikiPageRepository) {
        this.wikiPageReader = Objects.requireNonNull(wikiPageReader, "wikiPageReader must not be null");
        this.wikiPageRepository = Objects.requireNonNull(wikiPageRepository, "wikiPageRepository must not be null");
    }

    public void scrap(String rootUrl) {
        Objects.requireNonNull(rootUrl, "rootUrl must not be null");

        Queue<String> toVisit = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        toVisit.add(rootUrl);

        while (!toVisit.isEmpty()) {
            String currentUrl = toVisit.poll();
            if (!visited.add(currentUrl)) {
                continue;
            }

            WikiPage currentPage = wikiPageReader.read(currentUrl);
            wikiPageRepository.save(currentPage);

            for (String link : currentPage.getLinks()) {
                if (!visited.contains(link)) {
                    toVisit.add(link);
                }
            }
        }
    }
}
