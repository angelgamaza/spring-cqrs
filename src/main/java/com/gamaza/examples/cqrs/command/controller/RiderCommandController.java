package com.gamaza.examples.cqrs.command.controller;

import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPatchDto;
import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPostDto;
import com.gamaza.examples.cqrs.command.service.RiderCommandService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping(value = "/v1/riders")
public class RiderCommandController {

    // Injected services and utilies
    private final RiderCommandService service;

    public RiderCommandController(RiderCommandService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> save(@Valid @RequestBody RiderCommandPostDto data) {
        UUID result = service.save(data);
        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/v1/riders/{id}")
                .buildAndExpand(result)
                .toUri();

        return ResponseEntity
                .created(location)
                .body(
                        Map.of("id", result.toString())
                );
    }

    @PatchMapping(value = "/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @Valid @RequestBody RiderCommandPatchDto data) {
        service.patch(id, data);
        return ResponseEntity
                .noContent()
                .build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }

}