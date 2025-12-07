package com.sk.product_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;

//@Builder
@Schema(description = "Product creation Response")
public record ProductResponse(

//        @Schema(description = "Product ID", example = "69142c3023a3627e59d2dd39")
        String id,

//        @Schema(description = "Product name", example = "iPhone 17")
        String name,

//        @Schema(description = "SkuCode of product", example = "iPhone_17")
        String skuCode,

//        @Schema(description = "Description about the product", example = "This is the latest model of iPhone")
        String description,

//        @Schema(description = "Price of single product", example = "80000")
        BigDecimal price
) {
}
