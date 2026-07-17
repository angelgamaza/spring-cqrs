package com.gamaza.examples.cqrs.command.dto.response;

import java.util.UUID;

/**
 * Rider DTO for Command (Write) responses
 */
public record RiderCommandDto(UUID id, String name, Integer number, Integer championships, CountryCommandDto country) {
}
