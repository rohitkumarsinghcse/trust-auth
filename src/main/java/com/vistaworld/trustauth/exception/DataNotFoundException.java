package com.vistaworld.trustauth.exception;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.Serial;

@Getter
@RequiredArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class DataNotFoundException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 333656082558149639L;

    private final String message;
}