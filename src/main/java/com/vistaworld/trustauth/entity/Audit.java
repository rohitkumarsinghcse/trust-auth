package com.vistaworld.trustauth.entity;

import java.time.ZonedDateTime;
import java.util.UUID;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Audit {

    @Id
    private UUID id;
    private ZonedDateTime createdOn;
    private UUID createdBy;
    private ZonedDateTime updatedOn;
    private UUID updatedBy;
    private Boolean isDeleted = false;
}