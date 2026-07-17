package com.gamaza.examples.cqrs.query.dto;

import java.util.List;

/**
 * Rider DTO for Query (Read) filter operations
 */
public record RiderQueryFilterDto(String name, Integer number, Integer championships, List<String> countries) {
}