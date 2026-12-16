package com.ticket.booking.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ticket.booking.entity.BookingEntity;
import com.ticket.booking.repository.BookingRepository;
import com.ticket.booking.request.BookingRequest;
import com.ticket.booking.response.BookingResponse;

@Service
public class BookingService {

	@Autowired
	BookingRepository bookingRepository;

	public BookingResponse bookingTicket(BookingRequest bookingRequest) {

		BookingEntity bookingEntity = new BookingEntity();

		bookingEntity.setFrom(bookingRequest.getFrom());
		bookingEntity.setTo(bookingRequest.getTo());
		bookingEntity.setCoach_Class(bookingRequest.getCoach_Class());
		bookingEntity.setName(bookingRequest.getName());
		bookingEntity.setDoj(bookingRequest.getDoj());
		
		
		bookingEntity.setPnr(generatePNR());
		
		BookingEntity response = bookingRepository.save(bookingEntity);
		
		
		BookingResponse bookingResponse = new BookingResponse();
		
		if(response.getBooking_Id() > 0) {
			
			bookingResponse.setBookingDetails("you ticket has confirmed... your PNR: "+ response.getPnr());
			 bookingResponse.setMessage("CONFIRMED");
			 bookingResponse.setResponseCode(200);
			
		}
		
		    
			return bookingResponse;
		
	}
	
	private long generatePNR() {

	    Random random = new Random();

	    long pnr = 1000000000L + (long)(random.nextDouble() * 9000000000L);

	    return Long.valueOf(pnr);
	}

}
