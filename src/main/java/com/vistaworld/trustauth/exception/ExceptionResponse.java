package com.vistaworld.trustauth.exception;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Date;

@Data
@Builder
@RequiredArgsConstructor
public class ExceptionResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = 5696213099561556067L;

    private final String message;
    private final ZonedDateTime date;
}
