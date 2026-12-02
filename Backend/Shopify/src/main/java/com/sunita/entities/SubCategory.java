package com.sunita.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class SubCategory 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	
	@Column(nullable = false, unique= true)
	private String name;
	
	@ManyToOne
	@JoinColumn(name = "category_id") //FK of category
	@JsonProperty(access =Access.WRITE_ONLY)
	private Category category;
	
	@OneToMany(mappedBy = "subCategory")
	@JsonProperty(access =Access.WRITE_ONLY)
	private List<Product> products;

}
