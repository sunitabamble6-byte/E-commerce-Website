package com.sunita.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunita.entities.SubCategory;
import com.sunita.response_wrapper.CustomResponse;
import com.sunita.services.SubCategoryService;

@RestController
@RequestMapping("/api/v1")
public class SubCategoryController 
{
	@Autowired
	SubCategoryService subCategoryService;
	
	@PostMapping("/vendor/sub-categories")
	private ResponseEntity<CustomResponse> addSubCategory(@RequestBody SubCategory subCategory)
	{
		return subCategoryService.addSubCategory(subCategory);
	}

}
