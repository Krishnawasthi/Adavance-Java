package com.ola.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ola.entity.BookEntity;

@Repository
public interface BookRepository extends CrudRepository<BookEntity, Integer>{

}
