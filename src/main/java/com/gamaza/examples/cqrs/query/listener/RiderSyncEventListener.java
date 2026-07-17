package com.gamaza.examples.cqrs.query.listener;

import com.gamaza.examples.cqrs.common.event.RiderDeletedEvent;
import com.gamaza.examples.cqrs.common.event.RiderSavedEvent;
import com.gamaza.examples.cqrs.query.mapper.RiderQueryMapper;
import com.gamaza.examples.cqrs.query.repository.RiderQueryRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RiderSyncEventListener {

    // Injected services and utilities
    private final RiderQueryRepository repository;
    private final RiderQueryMapper mapper;

    public RiderSyncEventListener(RiderQueryRepository repository, RiderQueryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleRiderSavedEvent(RiderSavedEvent event) {
        repository.save(
                mapper.asDocument(event)
        );
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleRiderDeletedEvent(RiderDeletedEvent event) {
        repository.deleteById(event.id());
    }

}