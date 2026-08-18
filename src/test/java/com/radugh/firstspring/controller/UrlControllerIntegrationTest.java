package com.radugh.firstspring.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.radugh.firstspring.TestcontainersConfiguration;
import com.radugh.firstspring.controller.dto.*;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class UrlControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createAndRedirect_ShouldWorkEndToEnd() throws Exception {
        ShortenUrlRequest request = new ShortenUrlRequest("https://www.youtube.com");

        String responseJson = mockMvc.perform(post("/api/v1/urls")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.shortCode").exists())
            .andExpect(jsonPath("$.originalUrl").value("https://www.youtube.com"))
            .andReturn()
            .getResponse()
            .getContentAsString();

        String shortCode = objectMapper.readTree(responseJson).get("shortCode").asString();

        System.out.println("=== EXTRACTED SHORT CODE: " + shortCode + " ===");

        mockMvc.perform(get("/api/v1/urls/" + shortCode))
            .andExpect(status().isFound())
            .andExpect(header().string("location", "https://www.youtube.com"));
    }
}