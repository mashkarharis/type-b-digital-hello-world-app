package com.hello.app.controller;

import com.hello.app.service.NameValidationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloWorldController.class)
class HelloWorldControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NameValidationService nameValidationService;

    @Test
    void shouldReturnHelloResponse_whenNameIsValid() throws Exception {
        when(nameValidationService.isValid("John")).thenReturn(true);

        mockMvc.perform(get("/hello-world")
                        .param("name", "John"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello John"));
    }

    @Test
    void shouldReturnBadRequest_whenNameIsInvalid() throws Exception {
        when(nameValidationService.isValid("Zebra")).thenReturn(false);

        mockMvc.perform(get("/hello-world")
                        .param("name", "Zebra"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void shouldReturnBadRequest_whenNameIsEmpty() throws Exception {
        when(nameValidationService.isValid("")).thenReturn(false);

        mockMvc.perform(get("/hello-world")
                        .param("name", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }

    @Test
    void shouldReturnBadRequest_whenNameIsMissing() throws Exception {
        when(nameValidationService.isValid(null)).thenReturn(false);

        mockMvc.perform(get("/hello-world"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid Input"));
    }
}
