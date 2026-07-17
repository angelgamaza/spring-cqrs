package com.gamaza.examples.cqrs.command.entity;

import jakarta.persistence.*;

import java.util.UUID;

import static jakarta.persistence.GenerationType.UUID;

@Entity(name = "country")
@Table(
        name = "country",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_country_name", columnNames = "name"),
                @UniqueConstraint(name = "uk_country_code", columnNames = "code")
        }
)
public class CountryEntity {

    @Id
    @GeneratedValue(strategy = UUID)
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false, unique = true, length = 64)
    private String name;

    @Column(name = "code", nullable = false, unique = true, length = 2)
    private String code;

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
