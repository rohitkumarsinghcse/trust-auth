package com.vistaworld.trustauth.controller;

import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import com.vistaworld.trustauth.utils.ApiResponseUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vistaworld.trustauth.service.AuthService;
import lombok.RequiredArgsConstructor;

import static com.vistaworld.trustauth.constant.Constants.ApiVersioning.SLASH;
import static com.vistaworld.trustauth.constant.Constants.ApiVersioning.API;
import static com.vistaworld.trustauth.constant.Constants.ApiVersioning.VERSION_V1;
import static com.vistaworld.trustauth.constant.Constants.EndPoints.AUTH;

@RestController
@RequiredArgsConstructor
@RequestMapping(SLASH + API + SLASH + VERSION_V1 + SLASH + AUTH)
public class AuthController {

    private final AuthService service;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid CreateAccountProfileRequest request) {
        return ResponseEntity.created(ApiResponseUtil
                        .generateURI(SLASH + API + SLASH + VERSION_V1 + SLASH + AUTH,
                                service.create(request)))
                .build();
    }
}
