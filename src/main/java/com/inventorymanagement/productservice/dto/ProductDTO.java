package com.inventorymanagement.productservice.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductDTO {

    private Long productId;
    private String name;
    private String description;
    private Long categoryId;
    private BigDecimal price;
    private BigDecimal costPrice;
    private Integer quantityInStock;
    private Integer minThreshold;
    private Long warehouseId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Optional field as per your entity (used for demo/testing)
    private String varOcg; // __define-ocg__

    // -------- Constructors --------
    public ProductDTO() {}

    public ProductDTO(Long productId, String name, String description, Long categoryId,
                      BigDecimal price, BigDecimal costPrice, Integer quantityInStock,
                      Integer minThreshold, Long warehouseId, String status,
                      LocalDateTime createdAt, LocalDateTime updatedAt, String varOcg) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.price = price;
        this.costPrice = costPrice;
        this.quantityInStock = quantityInStock;
        this.minThreshold = minThreshold;
        this.warehouseId = warehouseId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.varOcg = varOcg;
    }

    // -------- Getters & Setters --------
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getCostPrice() { return costPrice; }
    public void setCostPrice(BigDecimal costPrice) { this.costPrice = costPrice; }

    public Integer getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(Integer quantityInStock) { this.quantityInStock = quantityInStock; }

    public Integer getMinThreshold() { return minThreshold; }
    public void setMinThreshold(Integer minThreshold) { this.minThreshold = minThreshold; }

    public Long getWarehouseId() { return warehouseId; }
    public void setWarehouseId(Long warehouseId) { this.warehouseId = warehouseId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getVarOcg() { return varOcg; }
    public void setVarOcg(String varOcg) { this.varOcg = varOcg; }
}
