package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accountStatusLogs")
public class AccountStatusLogController {

    private final AccountStatusLogService service;

    public AccountStatusLogController(AccountStatusLogService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
