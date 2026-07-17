package com.gamaza.examples.cqrs.command.mapper;

import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPatchDto;
import com.gamaza.examples.cqrs.command.dto.request.RiderCommandPostDto;
import com.gamaza.examples.cqrs.command.entity.CountryEntity;
import com.gamaza.examples.cqrs.command.entity.RiderEntity;
import com.gamaza.examples.cqrs.command.mapper.base.JsonNullableMapper;
import com.gamaza.examples.cqrs.common.event.RiderSavedEvent;
import org.mapstruct.*;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;


@Mapper(
        componentModel = SPRING,
        uses = JsonNullableMapper.class,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        typeConversionPolicy = ReportingPolicy.IGNORE
)
public interface RiderCommandMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "rider.name", target = "name")
    @Mapping(source = "country", target = "country")
    RiderEntity asEntity(RiderCommandPostDto rider, CountryEntity country);

    @InheritConfiguration
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "country", ignore = true)
    RiderEntity asEntity(@MappingTarget RiderEntity target, RiderCommandPatchDto source);

    @Mapping(source = "country.name", target = "country")
    RiderSavedEvent asSavedEvent(RiderEntity source);

}
