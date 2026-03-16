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
@ActiveProfiles("json")
class WikiScrapperJsonProfileIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private InMemoryWikiPageRepository repository;

    @BeforeEach
    void setUp() {
        repository.clear();
    }

    @Test
    void shouldUseJsonReaderWhenJsonProfileIsActive() throws Exception {
        mockMvc.perform(post("/wiki/scrap")
                .contentType(MediaType.APPLICATION_JSON)
                .content("\"http://wikiscrapper.test/site1\""))
            .andExpect(status().isOk());

        assertThat(repository.findAll())
            .extracting("title")
            .containsExactlyInAnyOrder("Json Site 1", "Json Site 2", "Json Site 3");
    }
}
