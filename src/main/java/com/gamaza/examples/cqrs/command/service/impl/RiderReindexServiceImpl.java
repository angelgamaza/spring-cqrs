package com.gamaza.examples.cqrs.command.service.impl;

import com.gamaza.examples.cqrs.command.entity.RiderEntity;
import com.gamaza.examples.cqrs.command.mapper.RiderCommandMapper;
import com.gamaza.examples.cqrs.command.repository.RiderCommandRepository;
import com.gamaza.examples.cqrs.command.service.RiderCommandReindexService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RiderReindexServiceImpl implements RiderCommandReindexService {

    // Logger
    private static final Logger log = LoggerFactory.getLogger(RiderReindexServiceImpl.class);

    // Injected services and utilities
    private final RiderCommandRepository repository;
    private final RiderCommandMapper mapper;
    private final ApplicationEventPublisher eventPublisher;

    public RiderReindexServiceImpl(RiderCommandRepository repository, RiderCommandMapper mapper, ApplicationEventPublisher eventPublisher) {
        this.repository = repository;
        this.mapper = mapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public void triggerFullReindex() {
        log.info("Starting manual CQRS reindex for all valid riders...");
        int count = 0;
        for (RiderEntity rider : repository.findAllByChampionshipsIsNotNull()) {
            log.info("Dispatching reindex event for rider: {}", rider.getName());
            eventPublisher.publishEvent(
                    mapper.asSavedEvent(rider)
            );
            ++count;
        }
        log.info("Successfully dispatched {} riders to the event bus for reindexing.", count);
    }

}