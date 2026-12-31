package com.vistaworld.trustauth.controller;

import com.vistaworld.trustauth.request.AccountLoginRequest;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import com.vistaworld.trustauth.utils.ApiResponseUtil;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vistaworld.trustauth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

import static com.vistaworld.trustauth.constant.Constants.ApiVersioning.*;
import static com.vistaworld.trustauth.constant.Constants.EndPoints.*;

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

    @PostMapping(path = SLASH + UPLOAD_PROFILE + SLASH + PATH_ID, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UUID> uploadProfilePhoto(
            @PathVariable UUID id,
            @RequestPart MultipartFile file) {
        return ResponseEntity.ok(service.uploadProfilePhoto(id, file)
        );
    }

    @PostMapping(SLASH + VERIFY + SLASH + PATH_ID)
    public ResponseEntity<UUID> verify(@PathVariable UUID id, @RequestParam String code) {
        return ResponseEntity.ok(service.verify(id, code));
    }

    @PostMapping(SLASH + SEND_VERIFICATION_CODE + SLASH + PATH_ID)
    public ResponseEntity<UUID> sendVfCode(@PathVariable UUID id) {
        return ResponseEntity.ok(service.sendVfCode(id));
    }

    @PostMapping(SLASH + TOKEN)
    public ResponseEntity<String> token(@RequestBody @Valid AccountLoginRequest request) {
        return ResponseEntity.ok(service.token(request));

    }

    @DeleteMapping
    public ResponseEntity<?> delete(@RequestParam(required = false) UUID id,
                                    @RequestParam(required = false) String all) {
        service.delete(id, all);
        return ResponseEntity.noContent().build();
    }
}

