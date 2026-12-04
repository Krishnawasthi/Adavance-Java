package com.rapido.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.rapido.request.BookingRequest;
import com.rapido.response.BookingResponse;
import com.rapido.service.BookingService;

@Controller
@RequestMapping("booking")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
    @PostMapping("book")
	public String bookRide(@ModelAttribute BookingRequest bookingrequest ) {
		System.out.println("BookingController.bookRide().....................");
		
	BookingResponse reponse =	bookingService.doRideBooking(bookingrequest);
		
		return "booking-confirmation";
		
		
	}
	
}
