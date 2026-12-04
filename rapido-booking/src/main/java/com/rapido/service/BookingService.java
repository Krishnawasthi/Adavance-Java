package com.rapido.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rapido.entity.BookingEntity;
import com.rapido.repository.BookingRepository;
import com.rapido.request.BookingRequest;
import com.rapido.response.BookingResponse;

@Service
public class BookingService {
	
	@Autowired
	BookingRepository  bookingRepository;
	public BookingResponse doRideBooking(BookingRequest bookingRequest) {
		
		System.out.println("BookingService.doRideBooking..................");
		 
		BookingEntity bookingEntity = new BookingEntity();
		bookingEntity.setCustomerName(bookingEntity.getCustomerName());
		bookingEntity.setDropLocation(bookingEntity.getDropLocation());
		bookingEntity.setPickupLocation(bookingEntity.getPickupLocation());
		bookingEntity.setEstimatedFare(bookingEntity.getEstimatedFare());
		bookingEntity.setVehicleType(bookingEntity.getVehicleType());
		
	BookingEntity bookingEntityResponse = bookingRepository.save(bookingEntity);
	if(bookingEntityResponse.getId() > 0 ) {
		
		System.out.println("Booking done.... your booking id is  "+ bookingEntityResponse.getId());
	}
		return new BookingResponse();
		
	}

}
