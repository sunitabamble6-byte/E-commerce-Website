package com.sunita.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sunita.entities.SubCategory;

@Repository
public interface SubCategoryRepository extends JpaRepository <SubCategory , Long> {
	
	boolean existsByNameAndCategoryId(String subCategoryName, long categoryId);

}
