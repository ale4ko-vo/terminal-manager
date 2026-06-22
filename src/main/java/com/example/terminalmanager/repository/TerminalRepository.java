package com.example.terminalmanager.repository;

import com.example.terminalmanager.model.Terminal;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TerminalRepository extends MongoRepository<Terminal, String> {
}
