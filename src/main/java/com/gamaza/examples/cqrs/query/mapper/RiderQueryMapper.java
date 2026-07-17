package com.gamaza.examples.cqrs.query.mapper;

import com.gamaza.examples.cqrs.common.event.RiderSavedEvent;
import com.gamaza.examples.cqrs.query.document.RiderDocument;
import com.gamaza.examples.cqrs.query.dto.RiderQueryDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = SPRING, unmappedSourcePolicy = IGNORE, unmappedTargetPolicy = IGNORE, typeConversionPolicy = IGNORE)
public interface RiderQueryMapper {

    /**
     * Document mappings
     */
    RiderDocument asDocument(RiderSavedEvent source);

    /**
     * DTO mappings
     */
    RiderQueryDto asDto(RiderDocument source);

}