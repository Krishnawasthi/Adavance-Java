package com.payment.gateway;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

	
	private PaymentAppilicationProperties paymentProperties;

	public PaymentGateway(PaymentAppilicationProperties paymentProperties) {
		super();
		this.paymentProperties = paymentProperties;
	}
	
	public String getType() {
		return paymentProperties.getType();
	}
	
	public int getRetryCount() {
		return paymentProperties.getRetryCount();
	}
	
	public int getTimeOut() {
		return paymentProperties.getTimeOut();
	}
}
