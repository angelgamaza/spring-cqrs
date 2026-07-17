package com.gamaza.examples.cqrs.query.service.impl;

import com.gamaza.examples.cqrs.common.exception.NotFoundException;
import com.gamaza.examples.cqrs.query.document.RiderDocument;
import com.gamaza.examples.cqrs.query.dto.RiderQueryDto;
import com.gamaza.examples.cqrs.query.dto.RiderQueryFilterDto;
import com.gamaza.examples.cqrs.query.mapper.RiderQueryMapper;
import com.gamaza.examples.cqrs.query.repository.RiderQueryRepository;
import com.gamaza.examples.cqrs.query.service.RiderQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RiderQueryServiceImpl implements RiderQueryService {

    // Injected services and utilities
    private final RiderQueryRepository repository;
    private final RiderQueryMapper mapper;

    public RiderQueryServiceImpl(RiderQueryRepository repository, RiderQueryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public RiderQueryDto findById(UUID id) {
        RiderDocument retrievedRider = repository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("rider", String.format("id=%s", id)));

        return mapper.asDto(retrievedRider);
    }

    @Override
    public Page<RiderQueryDto> search(Pageable pageable, RiderQueryFilterDto filter) {
        Page<RiderDocument> result = repository.searchByFilter(filter, pageable);
        return result.map(mapper::asDto);
    }
}
