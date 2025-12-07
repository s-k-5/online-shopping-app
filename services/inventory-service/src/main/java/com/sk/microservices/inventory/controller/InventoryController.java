package com.sk.microservices.inventory.controller;

import com.sk.microservices.inventory.dto.InventoryAddResponse;
import com.sk.microservices.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/inventories")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<Boolean> isInStock(@RequestParam String skuCode, @RequestParam Integer quantity) {
        log.info("[Api Call]: Request to check the inventory for item: [{}] with quantity: [{}]", skuCode, quantity);
        boolean inStock = inventoryService.isInStock(skuCode, quantity);

        log.info("[Api Success]: Inventory Checked for item: [{}] with quantity: [{}]", skuCode, quantity);

        if (inStock) {
            log.info("Given Item in Stock: {}", skuCode);
        } else {
            log.info("Given Item is not in stock: {}", skuCode);
        }

        return ResponseEntity.ok(inStock);
    }

    @PostMapping("/add/inventory")
    public ResponseEntity<InventoryAddResponse> addToInventory(@RequestParam String skuCode, @RequestParam Integer quantity) {
        log.info("[Api Call]: Request to add a product: [{}] to  the inventory with quantity: [{}]", skuCode, quantity);

        InventoryAddResponse response = inventoryService.addProductToInventory(skuCode, quantity);

        log.info("[Api Success]: Product: [{}] added to the inventory with quantity: [{}]", skuCode, quantity);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("product/all")
    public ResponseEntity<List<InventoryAddResponse>> findAllProducts() {
        log.info("[Api Call]: Request to find all products from inventory: ");

        List<InventoryAddResponse> responses = inventoryService.findAllProducts();

        log.info("[Api Success]: All products fetched from inventory with count: {}", responses.size());

        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

}
