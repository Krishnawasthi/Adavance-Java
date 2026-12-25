package com.categoryproduct.relationship.controller.category;

import com.categoryproduct.relationship.execption.globalExeception.GlobalExceptionHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.categoryproduct.relationship.entity.category.CategoryEntity;
import com.categoryproduct.relationship.request.category.CategoryRequest;
import com.categoryproduct.relationship.service.category.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("category")
public class CategoryController {
	
	private final GlobalExceptionHandler globalExceptionHandler;
	@Autowired
	private CategoryService categoryService;

	CategoryController(GlobalExceptionHandler globalExceptionHandler) {
		this.globalExceptionHandler = globalExceptionHandler;
	}
	
	@PostMapping("create")
	public String createCategory(@RequestBody CategoryRequest categoryRequest) {
		
		return categoryService.saveCategory(categoryRequest);
		
	}
	
	
	
	@GetMapping("find")
	public String findCategory(@RequestParam ("name") String name) {
		
		return categoryService.findCategory(name);
		
		
	}
	
	@GetMapping("getCategory_V1")
	public String  getCategoreis(@RequestParam int pageNumber, @RequestParam int pageSize) {
		
		return categoryService.findCategoreis(pageNumber, pageSize);
	}
	
	@GetMapping("getCategory_V2")
	public Page<CategoryEntity> getCategory(@RequestParam String name, @RequestParam int page, @RequestParam int size) {
		
		
		System.out.println("name "+ name);
		return categoryService.getCategory(name, page, size);
		
	}
	
}
