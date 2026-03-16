package com.example.wikiscrapper;

import com.example.wikiscrapper.domain.WikiScrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wiki")
public class WikiScrapperResource {

    private final WikiScrapper wikiScrapper;

    public WikiScrapperResource(WikiScrapper wikiScrapper) {
        this.wikiScrapper = wikiScrapper;
    }

    @PostMapping("/scrap")
    public ResponseEntity<Void> scrap(@RequestBody String rootLink) {
        wikiScrapper.scrap(normalize(rootLink));
        return ResponseEntity.ok().build();
    }

    private String normalize(String rawBody) {
        if (rawBody == null) {
            return null;
        }
        String trimmed = rawBody.trim();
        if (trimmed.startsWith("\"") && trimmed.endsWith("\"") && trimmed.length() >= 2) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
}
