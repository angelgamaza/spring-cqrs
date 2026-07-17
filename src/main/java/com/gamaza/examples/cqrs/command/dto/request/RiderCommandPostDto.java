package com.gamaza.examples.cqrs.command.dto.request;

import jakarta.validation.constraints.*;

import java.util.UUID;

/**
 * Rider DTO for POST Operations
 */
public record RiderCommandPostDto(

        @NotBlank(message = "Rider name cannot be blank")
        @Size(max = 128, message = "Name must not exceed 128 characters")
        String name,

        @NotNull(message = "Rider number is required")
        @Min(value = 0, message = "Rider number must be a non-negative integer")
        @Max(value = 99, message = "Rider number must be less than 100")
        Integer number,

        @Min(value = 0, message = "Championships must be a non-negative integer")
        Integer championships,

        @NotNull(message = "Country ID is required")
        UUID countryId

) {
}
