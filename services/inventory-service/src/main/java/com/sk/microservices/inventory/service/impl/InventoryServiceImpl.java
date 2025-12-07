package com.sk.microservices.inventory.service.impl;

import com.sk.microservices.inventory.dto.InventoryAddResponse;
import com.sk.microservices.inventory.dto.InventoryRequest;
import com.sk.microservices.inventory.dto.InventoryUpdateResponse;
import com.sk.microservices.inventory.exception.custom.ResourceNotFoundException;
import com.sk.microservices.inventory.mapper.InventoryMapper;
import com.sk.microservices.inventory.model.Inventory;
import com.sk.microservices.inventory.repository.InventoryRepository;
import com.sk.microservices.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;

    @Override
    public boolean isInStock(String skuCode, Integer quantity) {
        log.info("checking the inventory for item: [{}] with quantity: [{}]", skuCode, quantity);

        // Find an inventory for a given skuCode where quantity >= 0
        return inventoryRepository.existsBySkuCodeAndQuantityIsGreaterThanEqual(skuCode, quantity);

    }

    @Override
    public InventoryAddResponse addProductToInventory(String skuCode, Integer quantity) {
        // first check for the skuCode code if already present then update the existing quantity if not then create new record with skuCode.

        log.info("adding product: [{}] to inventory: ", skuCode);
        boolean isProductFound = inventoryRepository.existsBySkuCode(skuCode);
        Inventory newProduct = null;

        if (isProductFound) {
            // update the quantity only:
            Optional<Inventory> product = inventoryRepository.findBySkuCode(skuCode);
            if (product.isPresent()) {
                Inventory existingProduct = product.get();
                Integer newQuantity = existingProduct.getQuantity() + quantity;
                existingProduct.setQuantity(newQuantity);
                newProduct = existingProduct;
            }
        } else {
            // there is no product with given skuCode, create new product into inventory:
            newProduct = Inventory.builder()
                    .skuCode(skuCode)
                    .quantity(quantity)
                    .build();
        }

        assert newProduct != null;
        newProduct = inventoryRepository.save(newProduct);
        log.info("Product: [{}] added to inventory successfully with quantity: [{}] ", skuCode, quantity);
        return InventoryAddResponse.builder()
                .skuCode(newProduct.getSkuCode())
                .quantity(newProduct.getQuantity())
                .build();
    }

    @Override
    public List<InventoryAddResponse> findAllProducts() {
        log.info("fetching all product from inventory ...");
        List<Inventory> inventoryList = inventoryRepository.findAll();

        log.info("All products fetched successfully with count: {}", inventoryList.size());

        return inventoryList.stream().map(InventoryMapper::toInventoryAddResponse).toList();
    }

//    @Override
//    @KafkaListener(topics = "order-placed")
    public InventoryUpdateResponse updateInventory(InventoryRequest request) {
        log.info("Updating inventory for product: {}, order quantity: {}",
                request.skuCode(), request.quantity());

        // 1. Fetch existing inventory
        Inventory inventory = inventoryRepository.findBySkuCode(request.skuCode())
                .orElseThrow(() -> {
                    log.warn("Product not found in inventory. skuCode: {}", request.skuCode());
                    return new ResourceNotFoundException("Product not found with skuCode: " + request.skuCode());
                });

        // 2. Check if available
        if (inventory.getQuantity() < request.quantity()) {
            log.error("Not enough stock for skuCode: {} (available: {}, requested: {})",
                    request.skuCode(), inventory.getQuantity(), request.quantity());

            throw new IllegalStateException("Insufficient stock for product: " + request.skuCode());
        }

        // 3. Reduce stock
        int updatedQty = inventory.getQuantity() - request.quantity();
        inventory.setQuantity(updatedQty);

        // 4. Save new updated inventory
        Inventory updatedInventory = inventoryRepository.save(inventory);

        // 5. Log if quantity becomes zero
        if (updatedQty == 0) {
            log.warn("Inventory reached ZERO for skuCode: {}. Consider restocking!",
                    request.skuCode());
        }

        log.info("Inventory updated successfully. skuCode: {}, remaining quantity: {}",
                request.skuCode(), updatedQty);

        // 6. Prepare response
        return new InventoryUpdateResponse(
                updatedInventory.getSkuCode(),
                updatedInventory.getQuantity(),
                updatedQty == 0
                        ? "Inventory updated. Remaining quantity is ZERO!"
                        : "Inventory updated successfully!"
        );
    }


}
