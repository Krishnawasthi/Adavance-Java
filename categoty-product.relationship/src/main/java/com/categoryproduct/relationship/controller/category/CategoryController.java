package com.categoryproduct.relationship.controller.category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.categoryproduct.relationship.request.category.CategoryRequest;
import com.categoryproduct.relationship.service.category.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("category")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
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
	
	
	
}
