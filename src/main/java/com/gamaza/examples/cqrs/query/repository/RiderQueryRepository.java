package com.gamaza.examples.cqrs.query.repository;

import com.gamaza.examples.cqrs.query.document.RiderDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RiderQueryRepository extends ElasticsearchRepository<RiderDocument, UUID>, RiderQueryRepositoryCustom {
}
