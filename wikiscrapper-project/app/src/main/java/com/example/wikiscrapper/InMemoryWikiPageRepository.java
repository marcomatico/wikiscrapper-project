package com.example.wikiscrapper;

import com.example.wikiscrapper.domain.WikiPage;
import com.example.wikiscrapper.domain.WikiPageRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryWikiPageRepository implements WikiPageRepository {

    private final Map<String, WikiPage> storage = new ConcurrentHashMap<>();

    @Override
    public void save(WikiPage wikiPage) {
        storage.put(wikiPage.getUrl(), wikiPage);
    }

    public Collection<WikiPage> findAll() {
        return storage.values();
    }

    public void clear() {
        storage.clear();
    }
}
