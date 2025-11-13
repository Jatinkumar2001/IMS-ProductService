package com.inventorymanagement.productservice.dto;

import com.inventorymanagement.productservice.models.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ProductDTO {

    public static enum Status {
        ACTIVE,ARCHIVED
    }
    private Long id;
    private String name;
    private String description;
    private Long categoryId;
    private String category;
    private BigDecimal price;
    private BigDecimal costPrice;
    private Integer stock;
    private Integer minThreshold;
    private Long warehouseId;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Optional field as per your entity (used for demo/testing)
    private String varOcg; // __define-ocg__

    // -------- Constructors --------
    public ProductDTO() {
    }

    public ProductDTO(Long productId, String name, String description, Long categoryId,
                      BigDecimal price, BigDecimal costPrice, Integer quantityInStock,
                      Integer minThreshold, Long warehouseId, Status status,
                      LocalDateTime createdAt, LocalDateTime updatedAt, String varOcg) {
        this.id = productId;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.price = price;
        this.costPrice = costPrice;
        this.stock = quantityInStock;
        this.minThreshold = minThreshold;
        this.warehouseId = warehouseId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.varOcg = varOcg;
    }

    // -------- Getters & Setters --------
    public Long getId() {
        return id;
    }

    public void setId(Long productId) {
        this.id = productId;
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

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer quantityInStock) {
        this.stock = quantityInStock;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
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


    public static Product toEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }

        Product entity = new Product();

        // If dto has an ID (for update), set it; for new creation, it stays null
        entity.setProductId(dto.getCategoryId());

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());

        entity.setCategoryId(dto.getCategoryId());

        if (dto.getPrice() != null) {
            entity.setPrice(dto.getPrice());
        } else {
            entity.setPrice(BigDecimal.ZERO);
        }

        if (dto.getCostPrice() != null) {
            entity.setCostPrice(dto.getCostPrice());
        } else {
            entity.setCostPrice(BigDecimal.ZERO);
        }

        if (dto.getStock() != null) {
            entity.setQuantityInStock(dto.getStock());
        } else {
            entity.setQuantityInStock(0);
        }

        if (dto.getMinThreshold() != null) {
            entity.setMinThreshold(dto.getMinThreshold());
        } else {
            // maybe leave as default or a constant
            entity.setMinThreshold(5);
        }

        entity.setWarehouseId(dto.getWarehouseId());

        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus().name());
        } else {
            entity.setStatus("ACTIVE");
        }

        // For createdAt/updatedAt: usually for new entity, you set createdAt now,
        // for updates you may preserve earlier createdAt and just set updatedAt.
        if (dto.getCreatedAt() != null) {
            entity.setCreatedAt(dto.getCreatedAt());
        } else {
            entity.setCreatedAt(LocalDateTime.now());
        }
        entity.setUpdatedAt(LocalDateTime.now());  // always update updatedAt

        // varOcg is transient so we can copy it if needed (not persisted)
        entity.setVarOcg(dto.getVarOcg());

        return entity;
    }

    public static void updateEntityFromDto(ProductDTO dto, Product entity) {
        // Use this method when you already have a managed entity, and you want to update it
        if (dto == null || entity == null) {
            return;
        }

        // Do not modify ID (productId) here normally, entity is already persisted
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setCategoryId(dto.getCategoryId());

        if (dto.getPrice() != null) {
            entity.setPrice(dto.getPrice());
        }
        if (dto.getCostPrice() != null) {
            entity.setCostPrice(dto.getCostPrice());
        }
        if (dto.getStock() != null) {
            entity.setQuantityInStock(dto.getStock());
        }
        if (dto.getMinThreshold() != null) {
            entity.setMinThreshold(dto.getMinThreshold());
        }
        entity.setWarehouseId(dto.getWarehouseId());

        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus().name());
        }

        // retain original createdAt, just update updatedAt
        entity.setUpdatedAt(LocalDateTime.now());

        entity.setVarOcg(dto.getVarOcg());
    }

    public static List<ProductDTO> toDTOList(List<Product> list){
        return list.stream()
                .map(ProductDTO::toDto)
                .collect(Collectors.toList());
    }


    public static ProductDTO toDto(Product entity) {
        if (entity == null) {
            return null;
        }
        ProductDTO dto = new ProductDTO();
        dto.setId(entity.getProductId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setCategoryId(entity.getCategoryId());
        dto.setPrice(entity.getPrice());
        dto.setCostPrice(entity.getCostPrice());
        dto.setStock(entity.getQuantityInStock());
        dto.setMinThreshold(entity.getMinThreshold());
        dto.setWarehouseId(entity.getWarehouseId());
        dto.setStatus(Status.valueOf(entity.getStatus()));
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        // varOcg is transient — copy if present
        dto.setVarOcg(entity.getVarOcg());
        return dto;
    }

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
      
}
