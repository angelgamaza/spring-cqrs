package com.gamaza.examples.cqrs.common.event;

import java.util.UUID;

/**
 * Event fired when a rider with a valid championship count is saved or updated
 */
public record RiderSavedEvent(UUID id, String name, Integer number, Integer championships, String country) {
}
