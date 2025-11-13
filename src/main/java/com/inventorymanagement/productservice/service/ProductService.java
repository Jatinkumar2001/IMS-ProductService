package com.inventorymanagement.productservice.service;

import com.inventorymanagement.productservice.dto.ProductDTO;
import com.inventorymanagement.productservice.models.Product;
import com.inventorymanagement.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepository repository;

    public void addUpdateProduct(ProductDTO reqBody) {
       Product product =  ProductDTO.toEntity(reqBody);
       repository.save(product);
    }

    // fix archive results getting returned
    public List<ProductDTO> getProductList() {
       List<Product> list = repository.findAll();
       return ProductDTO.toDTOList(list);
    }

    public void archiveProduct(String id) {
        Product product = repository.findById(Long.parseLong(id)).get();
        product.setStatus(ProductDTO.Status.ARCHIVED.name());
        repository.save(product);
    }

    public ProductDTO getProductById(String id) {
        Optional<Product> product = repository.findById(Long.parseLong(id));
        return product.map(ProductDTO::toDto).orElse(null);
    }

	public List<ProductDTO> getProductList(List<Long> ids) {
	       List<Product> list = repository.findAllById(ids);
	       return ProductDTO.toDTOList(list);
	}
}
