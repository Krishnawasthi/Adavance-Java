package com.ola.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ola.entity.BookEntity;
import com.ola.repository.BookRepository;
import com.ola.request.BookRequest;
import com.ola.response.BookResponse;

@Service
public class BookService {
	
	@Autowired
	BookRepository bookRepository;
	
	public BookResponse doRideBooking(BookRequest bookRequest) {
		
		System.out.println("BookService.doRideBooking():::::::::::::::::::");
		
		BookEntity bookEntity = new BookEntity();
		
		bookEntity.setCustomerName(bookRequest.getCustomerName());
		bookEntity.setDropLocation(bookRequest.getDropLocation());
		bookEntity.setPickupLocation(bookRequest.getPickupLocation());
		bookEntity.setMobileNumber(bookRequest.getMobileNumber());
		bookEntity.setRideType(bookRequest.getRideType());
		
		
	BookEntity bookEntityResponse  = bookRepository.save(bookEntity);
	if(bookEntityResponse.getId() > 0) {
		
		
		System.out.println("booking done .. your bookig id is "+ bookEntityResponse.getId());
	}
	
	BookResponse bookResponse = new BookResponse();
	  
	bookResponse.setBookingId(bookEntityResponse.getId());
	bookResponse.setBookingStatus("confirmed");
	bookResponse.setCustomerName(bookEntityResponse.getCustomerName());
	
		return bookResponse;
	}

}
