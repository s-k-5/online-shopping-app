package com.sk.microservices.inventory.dto.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
@Schema(description = "Represents a standardized API error response")
public record ErrorResponse(

        @Schema(description = "Timestamp when the error occurred", example = "2025-08-02T12:45:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP status code of the error", example = "404")
        Integer status,

        @Schema(description = "Short HTTP error phrase", example = "NOT_FOUND")
        String errorCode,

        @Schema(description = "Detailed error message for debugging or client display", example = "User not found with ID: 5")
        String message,

        @Schema(description = "API endpoint path where the error occurred", example = "/api/products")
        String path
) {
}
