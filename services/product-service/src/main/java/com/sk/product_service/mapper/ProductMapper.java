package com.sk.product_service.mapper;

import com.sk.product_service.dto.request.ProductRequest;
import com.sk.product_service.dto.response.ProductResponse;
import com.sk.product_service.entity.Product;

public class ProductMapper {

    private ProductMapper() {

    }

    public static ProductResponse toDto(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSkuCode(),
                product.getDescription(),
                product.getPrice());
    }

    public static Product toEntity(ProductRequest request) {
        return Product.builder()
                .name(request.name())
                .skuCode(request.skuCode())
                .description(request.description())
                .price(request.price())
                .build();
    }
}

//import com.sk.product_service.dto.request.ProductRequest;
//import com.sk.product_service.dto.response.ProductResponse;
//import com.sk.product_service.entity.Product;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.ReportingPolicy;
//
//
//@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE) // ignore unmapped fields safely
//public interface ProductMapper {
//
//    // ENTITY -> RESPONSE-DTO
/// /    @Mapping(target = "id", source = "id")
/// /    @Mapping(target = "name", source = "name")
/// /    @Mapping(target = "skuCode", source = "skuCode")
/// /    @Mapping(target = "description", source = "description")
/// /    @Mapping(target = "price", source = "price")
//    ProductResponse toDto(Product product);
//
//    // REQUEST-DTO -> ENTITY
/// /    @Mapping(target = "name", source = "name")
/// /    @Mapping(target = "skuCode", source = "skuCode")
/// /    @Mapping(target = "description", source = "description")
/// /    @Mapping(target = "price", source = "price")
//    Product toEntity(ProductRequest request);
//
//}
//
/// *
//[WARNING] /Users/sandeep/Desktop/youtube-microservices-app/creating-again-online-shopping-app/product-service/src/main/java/com/sk/product_service/mapper/ProductMapper.java:[13,21] Unmapped target properties: "id, name, skuCode, description, price".
//
//-> Resolved:  unmappedTargetPolicy = ReportingPolicy.IGNORE
// */

