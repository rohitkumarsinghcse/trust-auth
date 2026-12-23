package com.vistaworld.trustauth.service;

import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import jakarta.validation.Valid;

import java.util.UUID;

public interface AuthService {

    UUID create(@Valid CreateAccountProfileRequest request);

    UUID verify(UUID id, String code);

    UUID sendVfCode(UUID id);
}
