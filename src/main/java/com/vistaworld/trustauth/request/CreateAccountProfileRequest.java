package com.vistaworld.trustauth.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Value;

@Value
public class CreateAccountProfileRequest {

    @NotBlank
    String username;
    String password;

    @NotBlank
    String firstName;
    String isSSO;
    String lastName;
    String gender;
    Boolean isActive;
}
