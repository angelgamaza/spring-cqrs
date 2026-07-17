package com.gamaza.examples.cqrs.query.repository.impl;

import com.gamaza.examples.cqrs.query.document.RiderDocument;
import com.gamaza.examples.cqrs.query.dto.RiderQueryFilterDto;
import com.gamaza.examples.cqrs.query.repository.RiderQueryRepositoryCustom;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Repository
public class RiderQueryRepositoryCustomImpl implements RiderQueryRepositoryCustom {

    // Injected services and utilities
    private final ElasticsearchOperations elasticsearchOperations;

    public RiderQueryRepositoryCustomImpl(ElasticsearchOperations elasticsearchOperations) {
        this.elasticsearchOperations = elasticsearchOperations;
    }

    @Override
    public Page<RiderDocument> searchByFilter(RiderQueryFilterDto filter, Pageable pageable) {
        // 1. Build the hits for search
        SearchHits<RiderDocument> searchHits = elasticsearchOperations.search(
                this.buildCriteriaQuery(filter, pageable),
                RiderDocument.class
        );
        // 2. Extract the documents from the SearchHits wrapper
        List<RiderDocument> documents = searchHits
                .getSearchHits()
                .stream()
                .map(SearchHit::getContent)
                .toList();

        // 3. Search and return
        return new PageImpl<>(documents, pageable, searchHits.getTotalHits());
    }

    /**
     * Builds the {@link CriteriaQuery} for the query execution
     *
     * @param filter   The filter to apply
     * @param pageable The {@link Page} to search
     * @return The resultant {@link CriteriaQuery}
     */
    private CriteriaQuery buildCriteriaQuery(RiderQueryFilterDto filter, Pageable pageable) {
        Criteria criteria = new Criteria();
        // Name field
        String name = filter.name();
        if (!StringUtils.isBlank(name)) {
            criteria.and(
                    new Criteria("name").contains(name)
            );
        }
        // Number field
        Integer number = filter.number();
        if (number != null) {
            criteria.and(
                    new Criteria("number").is(number)
            );
        }
        // Championships field
        Integer championships = filter.championships();
        if (championships != null) {
            criteria.and(
                    new Criteria("championships").is(championships)
            );
        }
        // Countries field
        List<String> countries = filter.countries();
        if (!CollectionUtils.isEmpty(countries)) {
            Criteria countryCriteria = countries
                    .stream()
                    .map(country -> new Criteria("country").contains(country))
                    .reduce(Criteria::or)
                    .orElseThrow();

            criteria.subCriteria(countryCriteria);
        }
        // Generate CriteriaQuery
        CriteriaQuery query = new CriteriaQuery(criteria);
        query.setPageable(pageable);

        return query;
    }

}