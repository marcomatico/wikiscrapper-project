package com.example.wikiscrapper;

import com.example.wikiscrapper.domain.WikiPageReader;
import com.example.wikiscrapper.domain.WikiPageRepository;
import com.example.wikiscrapper.domain.WikiScrapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WikiScrapperConfiguration {

    @Bean
    public WikiScrapper wikiScrapper(WikiPageReader wikiPageReader, WikiPageRepository wikiPageRepository) {
        return new WikiScrapper(wikiPageReader, wikiPageRepository);
    }
}
