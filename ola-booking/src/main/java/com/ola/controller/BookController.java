package com.ola.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ola.request.BookRequest;
import com.ola.response.BookResponse;
import com.ola.service.BookService;

@Controller
@RequestMapping("booking")
public class BookController {
	
	@Autowired
	BookService bookService;
	
   @PostMapping("book")
   public String doBook(@ModelAttribute BookRequest bookRequest, Model model) {	
	   
	   System.out.println("BookController.doBook()::::::::::::::::::::::::::");
	   
	  BookResponse response = bookService.doRideBooking(bookRequest);
	   
	  model.addAttribute("bookingResponse", response);
	  
	   return "booking-confirmation"; 
	   
   }

}
