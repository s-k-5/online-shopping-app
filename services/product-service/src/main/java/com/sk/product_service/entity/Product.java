package com.sk.product_service.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(value = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product extends BaseDocument {

    @Id
    private String id;

    private String name;

    @Indexed(unique = true)
    private String skuCode; // ensure unique values

    private String description;

    private BigDecimal price;

}