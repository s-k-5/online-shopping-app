package com.sk.microservices.inventory.service;

import com.sk.microservices.inventory.dto.InventoryAddResponse;
import com.sk.microservices.inventory.dto.InventoryRequest;
import com.sk.microservices.inventory.dto.InventoryUpdateResponse;

import java.util.List;

public interface InventoryService
{
    boolean isInStock(String skuCode, Integer quantity);

    InventoryAddResponse addProductToInventory(String skuCode, Integer quantity);

    List<InventoryAddResponse> findAllProducts();

//    InventoryUpdateResponse updateInventory(InventoryRequest request);
}
