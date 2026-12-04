package com.rapido.response;

public class BookingResponse {

    private String bookingId;
    private String bookingStatus;
    private String captainName;
    private String captainMobileNumber;
    private double finalFare;
    
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	public String getCaptainName() {
		return captainName;
	}
	public void setCaptainName(String captainName) {
		this.captainName = captainName;
	}
	public String getCaptainMobileNumber() {
		return captainMobileNumber;
	}
	public void setCaptainMobileNumber(String captainMobileNumber) {
		this.captainMobileNumber = captainMobileNumber;
	}
	public double getFinalFare() {
		return finalFare;
	}
	public void setFinalFare(double finalFare) {
		this.finalFare = finalFare;
	}

}