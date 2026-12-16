package com.ticket.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticket.booking.request.BookingRequest;
import com.ticket.booking.response.BookingResponse;
import com.ticket.booking.service.BookingService;

@RestController

@RequestMapping("confirmTicket/train")
public class BookingController {
	
	
	@Autowired
	BookingService bookingService;
	
	@PostMapping("booking")
	public BookingResponse book(@RequestBody BookingRequest bookingRequest) {
		
	BookingResponse response = 	bookingService.bookingTicket(bookingRequest);
		return response;

		
	}

}
