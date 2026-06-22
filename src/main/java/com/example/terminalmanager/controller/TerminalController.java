package com.example.terminalmanager.controller;

import com.example.terminalmanager.model.Terminal;
import com.example.terminalmanager.repository.TerminalRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/household", produces = MediaType.APPLICATION_JSON_VALUE)
public class TerminalController {

    private final TerminalRepository repository;

    public TerminalController(TerminalRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/terminals")
    public List<Terminal> listTerminals() {
        return repository.findAll();
    }

    @GetMapping("/terminals/{id}")
    public ResponseEntity<Terminal> getTerminalById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
