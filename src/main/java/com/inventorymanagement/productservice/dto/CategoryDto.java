package com.inventorymanagement.productservice.dto;
import com.inventorymanagement.productservice.models.Category;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class CategoryDto {
    private Long id;
    private String name;
    private String description;
    private Long parentId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CategoryDto> children;

    public CategoryDto() {
    }

    // Builder or all-args constructor
    public CategoryDto(Long id,
                       String name,
                       String description,
                       Long parentId,
                       String status,
                       LocalDateTime createdAt,
                       LocalDateTime updatedAt,
                       List<CategoryDto> children) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.parentId = parentId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.children = children;
    }

    // Getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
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

    public List<CategoryDto> getChildren() {
        return children;
    }

    public void setChildren(List<CategoryDto> children) {
        this.children = children;
    }

    // Static factory / converter from entity to dto
    public static CategoryDto fromEntity(Category entity, boolean includeChildren) {
        if (entity == null) {
            return null;
        }
        CategoryDto dto = new CategoryDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        if (entity.getParent() != null) {
            dto.setParentId(entity.getParent().getId());
        }

        if (includeChildren && entity.getChildren() != null) {
            dto.setChildren(
                    entity.getChildren().stream()
                            .map(child -> CategoryDto.fromEntity(child, false))
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // Optionally: convert DTO back to entity (if needed)
    public Category toEntity() {
        Category entity = new Category();
        entity.setId(this.id);
        entity.setName(this.name);
        entity.setDescription(this.description);
        entity.setStatus(this.status);
        // Note: handling parent & children must be done externally (e.g. via service)
        return entity;
    }
}

