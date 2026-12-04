package com.rapido.request;

public class BookingRequest {

    private String customerName;
    private String pickupLocation;
    private String dropLocation;
    private String vehicleType;
    private double estimatedFare;
    
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPickupLocation() {
		return pickupLocation;
	}
	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}
	public String getDropLocation() {
		return dropLocation;
	}
	public void setDropLocation(String dropLocation) {
		this.dropLocation = dropLocation;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public double getEstimatedFare() {
		return estimatedFare;
	}
	public void setEstimatedFare(double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}

}
