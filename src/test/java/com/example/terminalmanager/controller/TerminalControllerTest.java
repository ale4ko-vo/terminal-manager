package com.example.terminalmanager.controller;

import com.example.terminalmanager.model.Terminal;
import com.example.terminalmanager.repository.TerminalRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TerminalController.class)
class TerminalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TerminalRepository repository;

    @Test
    void listTerminals() throws Exception {
        when(repository.findAll()).thenReturn(List.of(
                new Terminal("1", "Kitchen Terminal", "online"),
                new Terminal("2", "Living Room Terminal", "offline")
        ));

        mockMvc.perform(get("/household/terminals"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].name").value("Kitchen Terminal"));
    }

    @Test
    void getTerminalById_found() throws Exception {
        when(repository.findById("1")).thenReturn(Optional.of(new Terminal("1", "Kitchen Terminal", "online")));

        mockMvc.perform(get("/household/terminals/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Kitchen Terminal"));
    }

    @Test
    void getTerminalById_notFound() throws Exception {
        when(repository.findById("missing")).thenReturn(Optional.empty());

        mockMvc.perform(get("/household/terminals/missing"))
                .andExpect(status().isNotFound());
    }
}
