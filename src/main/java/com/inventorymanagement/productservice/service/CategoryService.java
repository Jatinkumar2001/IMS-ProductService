package com.inventorymanagement.productservice.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagement.productservice.dto.CategoryDto;
import com.inventorymanagement.productservice.models.Category;
import com.inventorymanagement.productservice.repository.CategoryRepository;

@Service
public class CategoryService {
	
	@Autowired
	CategoryRepository repo;

	public String getCategoryById(Long categoryId) {
		if(categoryId!=null) {
			return repo.findById(categoryId).get().getName();			
		}
		return null;
	}

	public Map<Long, CategoryDto> getAllCategory() {
	    List<Category> categories = repo.findAll();

	    Map<Long, CategoryDto> output = categories.stream()
	        .collect(Collectors.toMap(
	            cat -> cat.getId(), 
	            cat -> {
	                CategoryDto dto = new CategoryDto();
	                // copy properties from cat to dto
	                dto.setId(cat.getId());
	                dto.setName(cat.getName());
	                // … other fields
	                return dto;
	            }
	        ));

	    return output;
	}


}
