package com.vistaworld.trustauth.entity;

import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table
@Data
@EqualsAndHashCode(callSuper = false)
public class Account extends Audit implements Serializable {

    @Serial
    private static final long serialVersionUID = -6580450507529780407L;

    private String username;
    private String type;
    private String passwordHash;
    private String passwordSalt;
    private String lastLogin;
    private String isSSO;
    private String status;
    private Boolean isActive;
}
