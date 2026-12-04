package com.rapido.repository;

import org.springframework.data.repository.CrudRepository;

import com.rapido.entity.BookingEntity;

public interface BookingRepository  extends CrudRepository<BookingEntity, Integer>{
	
	

}
