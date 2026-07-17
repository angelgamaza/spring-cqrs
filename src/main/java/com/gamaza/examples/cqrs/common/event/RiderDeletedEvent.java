package com.gamaza.examples.cqrs.common.event;

import java.util.UUID;

/**
 * Event fired when a rider is deleted from the database or when they are updated to an invalid state (championships = null)
 */
public record RiderDeletedEvent(UUID id) {
}