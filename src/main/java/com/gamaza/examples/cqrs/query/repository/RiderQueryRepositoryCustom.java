package com.gamaza.examples.cqrs.query.repository;

import com.gamaza.examples.cqrs.query.document.RiderDocument;
import com.gamaza.examples.cqrs.query.dto.RiderQueryFilterDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Custom repository for {@link RiderDocument} searches
 */
public interface RiderQueryRepositoryCustom {

    /**
     * Executes a dynamic Elasticsearch Criteria query based on the provided filter
     *
     * @param filter   The filter to apply
     * @param pageable The {@link Page} to search
     * @return The found data as a {@link Page} of {@link RiderDocument}
     */
    Page<RiderDocument> searchByFilter(RiderQueryFilterDto filter, Pageable pageable);

}