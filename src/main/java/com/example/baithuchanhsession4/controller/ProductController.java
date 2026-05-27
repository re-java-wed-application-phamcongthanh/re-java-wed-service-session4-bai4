package com.example.baithuchanhsession4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    static class Product {
        private String productId;
        private String name;
        private double price;

        public Product() {}

        public Product(String productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            this.price = price;
        }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    // Dữ liệu mock (giả lập Database)
    private List<Product> products = new ArrayList<>(List.of(
            new Product("P001", "Laptop Dell XPS", 1500.0),
            new Product("P002", "MacBook Pro 16", 2500.0)
    ));

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return products;
    }

    // 1. Cập nhật sản phẩm bằng PUT
    @PutMapping("/products/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody Product updatedProduct) {
        
        Optional<Product> existingProductOpt = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID: " + productId);
        }

        Product existingProduct = existingProductOpt.get();
        // Cập nhật toàn bộ thông tin
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());
        // (Không thay đổi productId)

        return ResponseEntity.ok(existingProduct);
    }

    // 2. Xóa sản phẩm bằng DELETE
    @DeleteMapping("/products/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable("productId") String productId) {
        
        boolean isRemoved = products.removeIf(p -> p.getProductId().equals(productId));

        if (!isRemoved) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID: " + productId + " để xoá.");
        }

        return ResponseEntity.ok("Thành công: Đã xoá sản phẩm " + productId);
    }
}
