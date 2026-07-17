package com.gamaza.examples.cqrs.query.service;

import com.gamaza.examples.cqrs.query.document.RiderDocument;
import com.gamaza.examples.cqrs.query.dto.RiderQueryDto;
import com.gamaza.examples.cqrs.query.dto.RiderQueryFilterDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

/**
 * Rider service for query operations
 */
public interface RiderQueryService {

    /**
     * Looks for the {@link RiderQueryDto} with the given ID
     *
     * @param id The {@link RiderDocument} ID
     * @return The found {@link RiderQueryDto}
     */
    RiderQueryDto findById(UUID id);

    /**
     * Looks for the {@link RiderQueryDto} compliant with the given {@link RiderQueryFilterDto} params
     *
     * @param pageable The {@link Page} to retrieve
     * @param filter   The filter to apply as {@link RiderQueryFilterDto}
     * @return The found data as a {@link Page} of {@link RiderQueryFilterDto}
     */
    Page<RiderQueryDto> search(Pageable pageable, RiderQueryFilterDto filter);

}
