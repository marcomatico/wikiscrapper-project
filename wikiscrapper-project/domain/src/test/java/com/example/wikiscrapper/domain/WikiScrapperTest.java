package com.example.wikiscrapper.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WikiScrapperTest {

    @Test
    void shouldScrapEntireGraphStartingFromRoot() {
        InMemoryReader reader = new InMemoryReader(Map.of(
            "http://wikiscrapper.test/site1", page("http://wikiscrapper.test/site1", "Site 1", List.of(
                "http://wikiscrapper.test/site2", "http://wikiscrapper.test/site3")),
            "http://wikiscrapper.test/site2", page("http://wikiscrapper.test/site2", "Site 2", List.of(
                "http://wikiscrapper.test/site3")),
            "http://wikiscrapper.test/site3", page("http://wikiscrapper.test/site3", "Site 3", List.of())
        ));
        RecordingRepository repository = new RecordingRepository();
        WikiScrapper scrapper = new WikiScrapper(reader, repository);

        scrapper.scrap("http://wikiscrapper.test/site1");

        assertEquals(List.of(
            "http://wikiscrapper.test/site1",
            "http://wikiscrapper.test/site2",
            "http://wikiscrapper.test/site3"
        ), repository.savedUrls());
    }

    @Test
    void shouldHandleLoopedPagesWithoutSavingThemTwice() {
        InMemoryReader reader = new InMemoryReader(Map.of(
            "http://wikiscrapper.test/site1", page("http://wikiscrapper.test/site1", "Site 1", List.of(
                "http://wikiscrapper.test/site2")),
            "http://wikiscrapper.test/site2", page("http://wikiscrapper.test/site2", "Site 2", List.of(
                "http://wikiscrapper.test/site1"))
        ));
        RecordingRepository repository = new RecordingRepository();
        WikiScrapper scrapper = new WikiScrapper(reader, repository);

        scrapper.scrap("http://wikiscrapper.test/site1");

        assertEquals(List.of(
            "http://wikiscrapper.test/site1",
            "http://wikiscrapper.test/site2"
        ), repository.savedUrls());
    }

    @Test
    void shouldThrowNotFoundWhenRootPageDoesNotExist() {
        InMemoryReader reader = new InMemoryReader(Map.of());
        RecordingRepository repository = new RecordingRepository();
        WikiScrapper scrapper = new WikiScrapper(reader, repository);

        assertThrows(WikiPageNotFoundException.class,
            () -> scrapper.scrap("http://wikiscrapper.test/missing"));
    }

    private static WikiPage page(String url, String title, List<String> links) {
        return new WikiPage(url, title, "content of " + title, links);
    }

    private static final class InMemoryReader implements WikiPageReader {
        private final Map<String, WikiPage> pages;

        private InMemoryReader(Map<String, WikiPage> pages) {
            this.pages = new LinkedHashMap<>(pages);
        }

        @Override
        public WikiPage read(String url) {
            WikiPage page = pages.get(url);
            if (page == null) {
                throw new WikiPageNotFoundException("Page not found: " + url);
            }
            return page;
        }
    }

    private static final class RecordingRepository implements WikiPageRepository {
        private final List<WikiPage> savedPages = new ArrayList<>();

        @Override
        public void save(WikiPage wikiPage) {
            savedPages.add(wikiPage);
        }

        private List<String> savedUrls() {
            return savedPages.stream().map(WikiPage::getUrl).toList();
        }
    }
}
