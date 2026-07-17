package com.gamaza.examples.cqrs.command.service;

/**
 * Rider service for command reindex
 */
public interface RiderCommandReindexService {

    /**
     * Triggers a full synchronization of all valid riders from PostgreSQL to Elasticsearch
     */
    void triggerFullReindex();

}