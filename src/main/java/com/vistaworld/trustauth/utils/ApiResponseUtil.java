package com.vistaworld.trustauth.utils;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

public class ApiResponseUtil {
    private ApiResponseUtil() {
        throw new AssertionError();
    }

    public static URI generateURI(String path, UUID id) {

        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path(path)
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
    }
}
