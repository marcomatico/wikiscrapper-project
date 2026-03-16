package com.example.wikiscrapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("html")
class WikiScrapperHtmlResourceIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private InMemoryWikiPageRepository repository;

    @BeforeEach
    void setUp() {
        repository.clear();
    }

    @Test
    void shouldReturn200AndScrapWholeWikiWithHtmlReader() throws Exception {
        mockMvc.perform(post("/wiki/scrap")
                .contentType(MediaType.APPLICATION_JSON)
                .content("\"http://wikiscrapper.test/site1\""))
            .andExpect(status().isOk());

        assertThat(repository.findAll())
            .extracting("url")
            .containsExactlyInAnyOrder(
                "http://wikiscrapper.test/site1",
                "http://wikiscrapper.test/site2",
                "http://wikiscrapper.test/site3"
            );
    }

    @Test
    void shouldReturn404WhenRootPageDoesNotExist() throws Exception {
        mockMvc.perform(post("/wiki/scrap")
                .contentType(MediaType.APPLICATION_JSON)
                .content("\"http://wikiscrapper.test/missing\""))
            .andExpect(status().isNotFound());
    }
}
