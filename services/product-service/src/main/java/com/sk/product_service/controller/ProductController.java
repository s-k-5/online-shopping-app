package com.sk.product_service.controller;

import com.sk.product_service.dto.request.ProductRequest;
import com.sk.product_service.dto.response.InventoryAddResponse;
import com.sk.product_service.dto.response.ProductResponse;
import com.sk.product_service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sk.product_service.dto.common.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Product", description = "Product related operations")
public class ProductController {

    private final ProductService productService;

    @Operation(
            summary = "Create a new Product",
            description = "This API creates a new Product in the inventory.",
            tags = {"Product"}
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Product Created Successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("[Api Call] Received request to create new product with skuCode: {}", request.skuCode());
        ProductResponse response = productService.createProduct(request);
        log.info("[Api Success] Product created with product ID: {}", response.id());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Fetch all products",
            description = "This API fetch all the products from the inventory.",
            tags = {"Product"}
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "All Products Fetched Successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        log.info("[Api Call] Received request to fetch all stored products");
        List<ProductResponse> allProducts = productService.getAllProducts();
        log.info("[Api Success] All fetched products count: {}", allProducts.size());

        return ResponseEntity.status(HttpStatus.OK).body(allProducts);

    }

    @PostMapping("/add/inventory")
    public ResponseEntity<InventoryAddResponse> addToInventory(@RequestParam String skuCode, @RequestParam Integer quantity) {
        log.info("[Api Call]: Request to add product: [{}] to inventory with quantity: [{}]", skuCode, quantity);
        InventoryAddResponse response = productService.addProductToInventory(skuCode, quantity);

        log.info("[Api Success]: product: [{}] added to inventory with quantity: [{}]", skuCode, quantity);

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }


}
