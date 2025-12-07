package com.sk.product_service.service;

import com.sk.product_service.dto.request.ProductRequest;
import com.sk.product_service.dto.response.InventoryAddResponse;
import com.sk.product_service.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest productRequest);

    List<ProductResponse> getAllProducts();

    InventoryAddResponse addProductToInventory(String skuCode, Integer quantity);
}
