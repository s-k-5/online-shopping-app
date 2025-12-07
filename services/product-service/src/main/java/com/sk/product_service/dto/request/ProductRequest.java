package com.sk.product_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

//@Builder
@Schema(description = "Product Creation Request")
public record ProductRequest(

//        @Schema(description = "Product name", example = "iPhone 17")
        @NotBlank(message = "name is required")
        String name,

//        @Schema(description = "SkuCode of product", example = "iPhone_17")
        @NotBlank(message = "skuCode is required")
        String skuCode,

//        @Schema(description = "Description about the product", example = "This is the latest model of iPhone")
        String description,

//        @Schema(description = "Price of single product", example = "80000")
        @NotNull(message = "price is required")
        @Positive(message = "price value should be positive only")
        BigDecimal price
) {
}
