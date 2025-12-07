package com.sk.order_service.dto.common;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorResponse(

        LocalDateTime timestamp,
        String message,
        String errorCode,
        Integer statusCode,
        String path
) {
}
