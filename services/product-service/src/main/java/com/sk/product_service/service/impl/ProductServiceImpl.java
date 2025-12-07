package com.sk.product_service.service.impl;

import com.sk.product_service.client.InventoryClient;
import com.sk.product_service.dto.request.ProductRequest;
import com.sk.product_service.dto.response.InventoryAddResponse;
import com.sk.product_service.dto.response.ProductResponse;
import com.sk.product_service.entity.Product;
import com.sk.product_service.exception.custom.DataConflictException;
import com.sk.product_service.mapper.ProductMapper;
import com.sk.product_service.repository.ProductRepository;
import com.sk.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final InventoryClient inventoryClient;
//    private final ProductMapper productMapper;


    @Override
    public ProductResponse createProduct(ProductRequest request) {
        // Todo:

        // add logic to automatically update the inventory service about the newly added product with quantity. for a new product which is not in the inventory added for the first time add the default quantity of 5

        // Call notification service to produce event: product.created

        log.info("Product create request with skuCode: {}", request.skuCode());

        if (productRepository.existsBySkuCode(request.skuCode())) {
            log.warn("skuCode already exists: [{}]", request.skuCode());
            throw new DataConflictException("Product the given skuCode is already exists: " + request.skuCode());
        }

        Product product = ProductMapper.toEntity(request);
        Product savedProduct = productRepository.save(product);
        log.info("Product Created successfully with productId: {}", savedProduct.getId());
        return ProductMapper.toDto(savedProduct);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all Product list ...");
        List<Product> allProducts = productRepository.findAll();

        log.info("All Product fetched successfully with count: {}", allProducts.size());
        return allProducts.stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Override
    public InventoryAddResponse addProductToInventory(String skuCode, Integer quantity) {
        log.info("adding product: {} to inventory with quantity: {}", skuCode, quantity);
        var response = inventoryClient.addToInventory(skuCode, quantity);

        log.info("product: {} added successfully to the  inventory with quantity: {}", response.skuCode(), response.quantity());
        return response;
    }
}
