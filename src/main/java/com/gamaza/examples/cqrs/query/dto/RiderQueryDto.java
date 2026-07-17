package com.gamaza.examples.cqrs.query.dto;

import java.util.UUID;

/**
 * Rider DTO for Query (Read) Operations
 */
public record RiderQueryDto(UUID id, String name, Integer number, Integer championships, String country) {
}