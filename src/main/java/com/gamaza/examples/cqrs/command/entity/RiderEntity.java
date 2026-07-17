package com.gamaza.examples.cqrs.command.entity;

import jakarta.persistence.*;

import java.util.UUID;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.UUID;

@Entity(name = "rider")
@Table(
        name = "rider",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_rider_name", columnNames = "name")
        }
)
public class RiderEntity {

    @Id
    @GeneratedValue(strategy = UUID)
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false, unique = true, length = 128)
    private String name;

    @Column(name = "number", nullable = false)
    private Integer number;

    @Column(name = "championships")
    private Integer championships;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(
            name = "country_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "fk_rider_country")
    )
    private CountryEntity country;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Integer getChampionships() {
        return championships;
    }

    public void setChampionships(Integer championships) {
        this.championships = championships;
    }

    public CountryEntity getCountry() {
        return country;
    }

    public void setCountry(CountryEntity country) {
        this.country = country;
    }

    /**
     * Determines if this rider meets the criteria to be indexed to the CQRS query model (ElasticSearch)
     */
    public boolean isEligibleForIndexing() {
        return this.championships != null;
    }

}
