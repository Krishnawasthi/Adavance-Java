package com.ola.request;

public class BookRequest {
	
	    private String customerName;
	    private String mobileNumber;
	    private String pickupLocation;
	    private String dropLocation;
	    private String rideType;
	    
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getMobileNumber() {
			return mobileNumber;
		}
		public void setMobileNumber(String mobileNumber) {
			this.mobileNumber = mobileNumber;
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
		public String getRideType() {
			return rideType;
		}
		public void setRideType(String rideType) {
			this.rideType = rideType;
		}

}
