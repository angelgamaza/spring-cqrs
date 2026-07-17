package com.gamaza.examples.cqrs.command.repository;

import com.gamaza.examples.cqrs.command.entity.RiderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RiderCommandRepository extends JpaRepository<RiderEntity, UUID> {

    /**
     * Checks if exist a {@link RiderEntity} in database with the given name
     *
     * @param name The name to check
     * @return True if the {@link RiderEntity} exists, false otherwise
     */
    boolean existsByName(String name);

    /**
     * Find all {@link RiderEntity} entities that have a non-null championships field.
     *
     * @return The {@link RiderEntity} {@link List} found
     */
    List<RiderEntity> findAllByChampionshipsIsNotNull();

}
