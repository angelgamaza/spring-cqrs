package com.gamaza.examples.cqrs.command.controller;

import com.gamaza.examples.cqrs.command.service.RiderCommandReindexService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(value = "/v1/admin/riders")
public class RiderCommandAdminController {

    // Injected services and utilities
    private final RiderCommandReindexService service;

    public RiderCommandAdminController(RiderCommandReindexService service) {
        this.service = service;
    }

    @PostMapping(value = "/reindex")
    public ResponseEntity<Map<String, String>> reindex() {
        service.triggerFullReindex();
        return ResponseEntity.ok(
                Map.of("message", "Full CQRS reindex triggered successfully")
        );
    }
}