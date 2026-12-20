package com.vistaworld.trustauth.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table
@Data
@EqualsAndHashCode(callSuper = false)
public class Profile extends Audit implements Serializable {

    @Serial
    private static final long serialVersionUID = 7264824710501777891L;

    private UUID accountId;
    private String firstName;
    private String lastName;
    private String gender;
    private String username;
    private Boolean isActive;

}
