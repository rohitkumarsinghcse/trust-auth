package com.vistaworld.trustauth.exception;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Getter
@RequiredArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class DataConflictException extends RuntimeException implements Serializable {
    @Serial
    private static final long serialVersionUID = 1742989392822943681L;
    private final String message;
}
