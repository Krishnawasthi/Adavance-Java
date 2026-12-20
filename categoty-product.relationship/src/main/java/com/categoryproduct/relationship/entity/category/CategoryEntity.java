package com.categoryproduct.relationship.entity.category;

import java.util.List;

import com.categoryproduct.relationship.entity.product.ProductEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "product_category")
public class CategoryEntity {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column
	private String name;
	private String cat_desc;
	private String Status;
	
	
	
	@OneToMany(mappedBy = "category" , cascade = CascadeType.ALL)
	
	//means a category have multiple products
    private List<ProductEntity> products;



	public long getId() {
		return id;
	}



	public void setId(long id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getCat_desc() {
		return cat_desc;
	}



	public void setCat_desc(String cat_desc) {
		this.cat_desc = cat_desc;
	}



	public String getStatus() {
		return Status;
	}



	public void setStatus(String status) {
		Status = status;
	}



	public List<ProductEntity> getProducts() {
		return products;
	}



	public void setProducts(List<ProductEntity> products) {
		this.products = products;
	}
	
	
	
	
	
	
}
