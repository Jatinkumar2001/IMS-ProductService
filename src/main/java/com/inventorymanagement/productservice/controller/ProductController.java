package com.inventorymanagement.productservice.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventorymanagement.productservice.dto.CategoryDto;
import com.inventorymanagement.productservice.dto.ProductDTO;
import com.inventorymanagement.productservice.service.CategoryService;
import com.inventorymanagement.productservice.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    ProductService service;
    
    @Autowired
    CategoryService cService;

    @PostMapping("/add")
    public ResponseEntity<Void> addProduct(@RequestBody ProductDTO reqBody) {
        service.addUpdateProduct(reqBody);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable String id) {
        ProductDTO productDTO = service.getProductById(id);
        productDTO.setCategory(cService.getCategoryById(productDTO.getCategoryId()));
        return ResponseEntity.status(HttpStatus.OK).body(productDTO);
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<Void> addProduct(@PathVariable String id) {
        service.archiveProduct(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


    @GetMapping("/fetchAll")
    public ResponseEntity<List<ProductDTO>> getProductList() {
        List<ProductDTO> list = service.getProductList();
        Map<Long,CategoryDto> cDTo = cService.getAllCategory();
        list.stream().forEach(product -> product.setCategory(cDTo.get(product.getCategoryId()).getName()));
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }
    
    @PostMapping("/fetchAll")
    public ResponseEntity<List<ProductDTO>> getProductList(@RequestBody List<Long> ids) {
        List<ProductDTO> list = service.getProductList(ids);
        Map<Long,CategoryDto> cDTo = cService.getAllCategory();
        list.stream().forEach(product -> product.setCategory(cDTo.get(product.getCategoryId()).getName()));
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }


}
