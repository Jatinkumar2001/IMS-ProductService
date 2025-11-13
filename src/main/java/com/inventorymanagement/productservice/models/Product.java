package com.inventorymanagement.productservice.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "product")
public class Product {
	 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto increment (matches BIGINT)
    @Column(name = "product_id")
    private Long productId;

    @Column(nullable = false, length = 255)
    private String name;  // Product name

    @Column(columnDefinition = "TEXT")
    private String description;  // Optional product description

    @Column(name = "category_id")
    private Long categoryId;  // FK to category table

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price = BigDecimal.ZERO;  // Selling price

    @Column(name = "cost_price", precision = 10, scale = 2)
    private BigDecimal costPrice = BigDecimal.ZERO;  // Cost price from supplier

    @Column(name = "quantity_in_stock")
    private Integer quantityInStock = 0;  // Current stock count

    @Column(name = "min_threshold")
    private Integer minThreshold = 5;  // Minimum stock level before alert

    @Column(name = "warehouse_id")
    private Long warehouseId;  // FK to warehouse table

    @Column(length = 20)
    private String status = "ACTIVE";  // ACTIVE / INACTIVE / DISCONTINUED

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    // __define-ocg__
    private String varOcg; // Optional variable placeholder for testing or custom logic

    // -------- Getters & Setters --------

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public Integer getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(Integer quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public Integer getMinThreshold() {
        return minThreshold;
    }

    public void setMinThreshold(Integer minThreshold) {
        this.minThreshold = minThreshold;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getVarOcg() {
        return varOcg;
    }

    public void setVarOcg(String varOcg) {
        this.varOcg = varOcg;
    }
}

