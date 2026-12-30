package com.vistaworld.trustauth.service;

import com.vistaworld.trustauth.request.AccountLoginRequest;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface AuthService {

    UUID create(@Valid CreateAccountProfileRequest request);

    UUID verify(UUID id, String code);

    UUID sendVfCode(UUID id);

    UUID uploadProfilePhoto(UUID id, MultipartFile file);

    String token(@Valid AccountLoginRequest request);

    void delete(UUID id, String all);
}
