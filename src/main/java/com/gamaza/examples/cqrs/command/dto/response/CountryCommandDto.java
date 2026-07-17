package com.gamaza.examples.cqrs.command.dto.response;

import java.util.UUID;

/**
 * Country DTO for Command (Write) responses
 */
public record CountryCommandDto(UUID id, String name, String code) {
}
