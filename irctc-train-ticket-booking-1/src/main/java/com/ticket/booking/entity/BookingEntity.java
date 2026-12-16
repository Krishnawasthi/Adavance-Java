package com.ticket.booking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking")
public class BookingEntity {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
	private int booking_Id;
	
	@Column (name = "From_Station")
	private String from;
	
	@Column (name = "To_Station")
	private String to;
	
	@Column (name = "Class")
	private String coach_Class;
	private String doj;
	private String name;
	private long pnr;
	
	public long getPnr() {
		return pnr;
	}
	public void setPnr(long pnr) {
		this.pnr = pnr;
	}
	public int getBooking_Id() {
		return booking_Id;
	}
	public void setBooking_Id(int booking_Id) {
		this.booking_Id = booking_Id;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getCoach_Class() {
		return coach_Class;
	}
	public void setCoach_Class(String coach_Class) {
		this.coach_Class = coach_Class;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
   

}
