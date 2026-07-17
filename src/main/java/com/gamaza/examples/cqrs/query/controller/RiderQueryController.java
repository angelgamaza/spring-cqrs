package com.gamaza.examples.cqrs.query.controller;

import com.gamaza.examples.cqrs.query.dto.RiderQueryDto;
import com.gamaza.examples.cqrs.query.dto.RiderQueryFilterDto;
import com.gamaza.examples.cqrs.query.service.RiderQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/v1/riders")
public class RiderQueryController {

    // Injected services and utilities
    private final RiderQueryService service;

    public RiderQueryController(RiderQueryService service) {
        this.service = service;
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<RiderQueryDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(
                service.findById(id)
        );
    }

    @PostMapping(value = "/search")
    public ResponseEntity<Page<RiderQueryDto>> search(
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer size,
            @RequestBody RiderQueryFilterDto filter
    ) {
        return ResponseEntity.ok(
                service.search(
                        PageRequest.of(page, size),
                        filter
                )
        );
    }

}