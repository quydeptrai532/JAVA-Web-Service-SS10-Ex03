package com.example.ex03.service;

import com.example.ex03.model.dto.InventoryRequest;
import com.example.ex03.model.entity.Product;
import com.example.ex03.model.entity.WarehouseKeeper;
import com.example.ex03.repository.ProductRepository;
import com.example.ex03.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    public WarehouseKeeper createKeeper(WarehouseKeeper keeper) {
        return keeperRepository.save(keeper);
    }
    @Transactional(rollbackFor = Exception.class)
    public void importStock(InventoryRequest req) throws InterruptedException {
        if(req.getQuantity() == 9999) {
            Thread.sleep(600);
        }

        validateKeeper(req.getKeeperId());
        Product product = validateSku(req.getSku());
        productRepository.increaseQuantity(req.getSku(), req.getQuantity());
    }
    @Transactional(rollbackFor = Exception.class)
    public void exportStock(InventoryRequest req) {
        validateKeeper(req.getKeeperId());
        Product product = validateSku(req.getSku());
        if (product.getQuantity() < req.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
        productRepository.decreaseQuantity(req.getSku(), req.getQuantity());
    }
    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5L);
    }
    private void validateKeeper(Long keeperId) {
        keeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy nhân viên kho có ID: " + keeperId));
    }
    private Product validateSku(String sku) {
        return productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm với mã SKU: " + sku));
    }
}