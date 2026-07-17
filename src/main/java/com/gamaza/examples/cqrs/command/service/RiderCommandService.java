package com.gamaza.examples.cqrs.command.service;

import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPatchDto;
import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPostDto;
import com.gamaza.examples.cqrs.command.entity.RiderEntity;

import java.util.UUID;

/**
 * Rider service for command operations
 */
public interface RiderCommandService {

    /**
     * Saves a {@link RiderEntity} with the given {@link RiderCommandPostDto} data
     *
     * @param data The {@link RiderCommandPostDto} data
     * @return The created {@link RiderEntity} ID
     */
    UUID save(RiderCommandPostDto data);

    /**
     * Pacthes the {@link RiderEntity} with the given ID with the given {@link RiderCommandPatchDto} data
     *
     * @param id   The {@link RiderEntity} ID
     * @param data The {@link RiderCommandPatchDto} updated data
     */
    void patch(UUID id, RiderCommandPatchDto data);

    /**
     * Deletes the {@link RiderEntity} with the given ID
     *
     * @param id The {@link RiderEntity} ID
     */
    void delete(UUID id);

}
