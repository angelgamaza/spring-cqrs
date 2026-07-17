package com.gamaza.examples.cqrs.command.repository;

import com.gamaza.examples.cqrs.command.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CountryCommandRepository extends JpaRepository<CountryEntity, UUID> {
}
