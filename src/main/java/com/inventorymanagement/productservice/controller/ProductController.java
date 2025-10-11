package com.inventorymanagement.productservice.controller;


import com.inventorymanagement.productservice.dto.ProductDTO;
import com.inventorymanagement.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/add")
    public ResponseEntity<Void> addProduct(@RequestBody ProductDTO reqBody) {
        service.addUpdateProduct(reqBody);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable String id){
        ProductDTO productDTO =  service.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(productDTO);
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<Void> addProduct(@PathVariable String id) {
        service.archiveProduct(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


    @GetMapping("/fetchAll")
    public ResponseEntity<List<ProductDTO>> getProductList(){
        List<ProductDTO> list = service.getProductList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }



}
