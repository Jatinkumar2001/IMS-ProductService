package com.inventorymanagement.productservice.service;

import com.inventorymanagement.productservice.dto.ProductDTO;
import com.inventorymanagement.productservice.models.Product;
import com.inventorymanagement.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository repository;

    public void addUpdateProduct(ProductDTO reqBody) {
       Product product =  ProductDTO.toEntity(reqBody);
       repository.save(product);
    }

    public List<ProductDTO> getProductList() {
       List<Product> list =  repository.findAll();
       return ProductDTO.toDTOList(list);
    }
}
