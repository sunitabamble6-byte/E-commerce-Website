package com.sunita.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sunita.entities.Category;
import com.sunita.repositories.CategoryRepository;
import com.sunita.response_wrapper.CustomResponse;
import com.sunita.response_wrapper.Response;

@Service
public class CategoryService 
{
	@Autowired
	CategoryRepository categoryRepository;
	
	@Autowired
	Response response;
	
	public ResponseEntity<CustomResponse> addCatggory(Category category)
	{
		if(categoryRepository.existsByName(category.getName()))
		{
			return  response.send("Category Already exists", null , HttpStatus.FOUND);
		}
		Category savedCategory=categoryRepository.save(category);
		return response.send("Category added", savedCategory, HttpStatus.OK);
	}
	
	public ResponseEntity<CustomResponse> getAllCategories()
	{
		List<Category> categories=categoryRepository.findAll();
		return response.send("Following categories found",categories , HttpStatus.OK);
	
		
	}
	

}
