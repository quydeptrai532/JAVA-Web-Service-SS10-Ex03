package com.example.ex03.controller;

import com.example.ex03.model.dto.InventoryRequest;
import com.example.ex03.model.entity.Product;
import com.example.ex03.model.entity.WarehouseKeeper;
import com.example.ex03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(inventoryService.createProduct(product));
    }

    @PostMapping("/keepers")
    public ResponseEntity<?> createKeeper(@RequestBody WarehouseKeeper keeper) {
        return ResponseEntity.ok(inventoryService.createKeeper(keeper));
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<?> importStock(@RequestBody InventoryRequest request) {
        try {
            inventoryService.importStock(request);
            return ResponseEntity.ok("Nhập kho thành công mã SKU: " + request.getSku());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi hệ thống khi nhập kho.");
        }
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<?> exportStock(@RequestBody InventoryRequest request) {
        try {
            inventoryService.exportStock(request);
            return ResponseEntity.ok("Xuất kho thành công mã SKU: " + request.getSku());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi hệ thống khi xuất kho.");
        }
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<?> getLowStock() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}