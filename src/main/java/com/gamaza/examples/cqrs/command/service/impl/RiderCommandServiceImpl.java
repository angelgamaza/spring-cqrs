package com.gamaza.examples.cqrs.command.service.impl;

import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPatchDto;
import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPostDto;
import com.gamaza.examples.cqrs.command.entity.CountryEntity;
import com.gamaza.examples.cqrs.command.entity.RiderEntity;
import com.gamaza.examples.cqrs.command.mapper.RiderCommandMapper;
import com.gamaza.examples.cqrs.command.repository.CountryCommandRepository;
import com.gamaza.examples.cqrs.command.repository.RiderCommandRepository;
import com.gamaza.examples.cqrs.command.service.RiderCommandService;
import com.gamaza.examples.cqrs.common.event.RiderDeletedEvent;
import com.gamaza.examples.cqrs.common.exception.AlreadyExistsException;
import com.gamaza.examples.cqrs.common.exception.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class RiderCommandServiceImpl implements RiderCommandService {

    // Logger declaration
    private static final Logger log = LoggerFactory.getLogger(RiderCommandServiceImpl.class);

    // Class constants
    private static final String ID_FORMATTER = "id=%s";
    private static final String NAME_FORMATTER = "name=%s";

    // Injected services and utilities
    private final RiderCommandRepository repository;
    private final RiderCommandMapper mapper;
    private final CountryCommandRepository countryRepository;
    private final ApplicationEventPublisher eventPublisher;

    public RiderCommandServiceImpl(RiderCommandRepository repository, RiderCommandMapper mapper, CountryCommandRepository countryRepository, ApplicationEventPublisher eventPublisher) {
        this.repository = repository;
        this.mapper = mapper;
        this.countryRepository = countryRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public UUID save(RiderCommandPostDto data) {
        // Check if the rider already exists
        if (repository.existsByName(data.name())) {
            throw new AlreadyExistsException("rider", String.format(NAME_FORMATTER, data.name()));
        }
        // Check if the received country exists
        CountryEntity country = countryRepository
                .findById(data.countryId())
                .orElseThrow(() -> new NotFoundException("country", String.format(ID_FORMATTER, data.countryId())));

        // Save the entity in database
        RiderEntity savedRider = repository.save(
                mapper.asEntity(data, country)
        );
        // Publish to ElasticSearch (If valid)
        if (savedRider.isEligibleForIndexing()) {
            log.info("Dispatching CQRS sync event for new rider: {}", savedRider.getName());
            eventPublisher.publishEvent(
                    mapper.asSavedEvent(savedRider)
            );
        }
        return savedRider.getId();
    }

    @Override
    @Transactional
    public void patch(UUID id, RiderCommandPatchDto data) {
        // Check if the rider name already exists (If updated)
        RiderEntity retrievedRider = this.internalFindById(id);
        if (data.name() != null && data.name().isPresent()) {
            String name = data.name().get();
            if (!name.equals(retrievedRider.getName()) && repository.existsByName(name)) {
                throw new AlreadyExistsException("rider", String.format(NAME_FORMATTER, name));
            }
        }
        // Capture the current CQRS state before applying changes
        boolean wasIndexed = retrievedRider.isEligibleForIndexing();
        // Check if the received country (in the case) exists and update it
        RiderEntity updatedRider = mapper.asEntity(retrievedRider, data);
        if (data.countryId() != null && data.countryId().isPresent()) {
            UUID countryId = data.countryId().get();
            CountryEntity country = countryRepository
                    .findById(countryId)
                    .orElseThrow(() -> new NotFoundException("country", String.format(ID_FORMATTER, countryId)));

            updatedRider.setCountry(country);
        }
        // Update the entity in database
        repository.save(updatedRider);
        // Evaluate and dispatch CQRS events for Elasticsearch
        this.handleCqrsTransition(updatedRider, wasIndexed);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        // Look for the Rider with the given ID
        RiderEntity retrievedRider = this.internalFindById(id);
        // Capture CQRS state
        boolean wasIndexed = retrievedRider.isEligibleForIndexing();
        // Delete the Rider and reindex if it was actually in Elasticsearch
        repository.delete(retrievedRider);
        if (wasIndexed) {
            eventPublisher.publishEvent(
                    new RiderDeletedEvent(id)
            );
        }
    }

    /**
     * Internal method to find an {@link RiderEntity} by id
     *
     * @param id The {@link RiderEntity} ID
     * @return The found {@link RiderEntity}
     */
    private RiderEntity internalFindById(UUID id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("rider", String.format(ID_FORMATTER, id)));
    }

    /**
     * Evaluates the state transition of a {@link RiderEntity} to determine the appropriate QRS event to publish for read-side synchronization
     *
     * @param rider      The updated {@link RiderEntity} representing the current state
     * @param wasIndexed True if the rider met the synchronization criteria before the update, false otherwise
     */
    private void handleCqrsTransition(RiderEntity rider, boolean wasIndexed) {
        boolean mustBeIndexed = rider.getChampionships() != null;
        if (mustBeIndexed) {
            log.info("Dispatching CQRS sync event for rider ID: {}", rider.getId());
            eventPublisher.publishEvent(
                    mapper.asSavedEvent(rider)
            );
        } else if (wasIndexed) {
            log.info("Rider ID {} transitioned to invalid state. Dispatching delete event.", rider.getId());
            eventPublisher.publishEvent(
                    new RiderDeletedEvent(rider.getId())
            );
        }
    }

}
