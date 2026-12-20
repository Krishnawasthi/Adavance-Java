package com.categoryproduct.relationship.repository.cateogry;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.categoryproduct.relationship.entity.category.CategoryEntity;

@Repository
public interface CategoryRepository  extends  CrudRepository<CategoryEntity, Long>{

}
