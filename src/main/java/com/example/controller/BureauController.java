package com.example.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.BureauResponse;
import com.example.service.MockBureauService;

@RestController
@RequestMapping("/bureau")
public class BureauController {

    private final MockBureauService service;

    public BureauController(MockBureauService service) {
        this.service = service;
    }

    @GetMapping("/{ssn}")
    public ResponseEntity<BureauResponse> getBureau(@PathVariable String ssn) {
        return ResponseEntity.ok(service.getBySsn(ssn));
    }
}