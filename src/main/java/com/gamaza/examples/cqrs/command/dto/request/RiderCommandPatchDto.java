package com.gamaza.examples.cqrs.command.dto.request;

import jakarta.validation.constraints.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.UUID;

/**
 * Rider DTO for PATCH Operations
 */
public record RiderCommandPatchDto(

        @NotBlank(message = "Rider name cannot be blank")
        @Size(max = 128, message = "Name must not exceed 128 characters")
        JsonNullable<String> name,

        @NotNull(message = "Rider number is required")
        @Min(value = 0, message = "Rider number must be a non-negative integer")
        @Max(value = 99, message = "Rider number must be less than 100")
        JsonNullable<Integer> number,

        @Min(value = 0, message = "Championships must be a non-negative integer")
        JsonNullable<Integer> championships,

        @NotNull(message = "Country ID is required")
        JsonNullable<UUID> countryId

) {
}
