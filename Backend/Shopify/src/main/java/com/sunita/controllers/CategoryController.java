package com.sunita.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunita.entities.Category;
import com.sunita.response_wrapper.CustomResponse;
import com.sunita.services.CategoryService;

@RestController
@RequestMapping("/api/v1")
public class CategoryController 
{
	
	@Autowired
	CategoryService categoryService;
	
	@PostMapping("/vendor/categories")
	public ResponseEntity<CustomResponse> addCatggory(@RequestBody Category category)
	{
		return categoryService.addCatggory(category);
	}
	
	@GetMapping("/vendor/categories")
	public ResponseEntity<CustomResponse> getAllCategories()
	{
		return categoryService.getAllCategories();
	}
	
	@GetMapping("/get/categories")
	public ResponseEntity<CustomResponse> getCategories()
	{
		return categoryService.getAllCategories();
	
	}

}
