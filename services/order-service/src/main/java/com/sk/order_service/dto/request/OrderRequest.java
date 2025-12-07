package com.sk.order_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderRequest(
        @NotBlank(message = "skuCode should not blank")
        String skuCode,

        @NotNull(message = "price should not be null")
        @Positive(message = "price should be positive")
        BigDecimal price,

        @NotNull(message = "quantity should not be null")
        @Positive(message = "quantity should be positive")
        Integer quantity,

        UserDetails userDetails // this details already coming from UI

) {

    public record UserDetails
            (
                    String email,
                    String firstName,
                    String lastName
            ) {
    }
}
