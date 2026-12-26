package com.payment.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
 
	private String type;
	private int retryCount;
	
	public PaymentGateway(@Value("${payment-property.type}")  String type, @Value("${payment-property.retry-count}") int retryCount) {
		super();
		this.type = type;
		this.retryCount = retryCount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getRetryCount() {
		return retryCount;
	}

	public void setRetryCount(int retryCount) {
		this.retryCount = retryCount;
	}
	
	
//	private PaymentAppilicationProperties paymentProperties;
//
//	public PaymentGateway(PaymentAppilicationProperties paymentProperties) {
//		super();
//		this.paymentProperties = paymentProperties;
//	}
//	
//	public String getType() {
//		return paymentProperties.getType();
//	}
//	
//	public int getRetryCount() {
//		return paymentProperties.getRetryCount();
//	}
//	
//	public int getTimeOut() {
//		return paymentProperties.getTimeOut();
//	}
//	public boolean isEnablePayment() {
//		return paymentProperties.isEnablePayment();
//	}
//	
//	public void print() {
//		
//		 System.out.println(paymentProperties.getType());
//	        System.out.println(paymentProperties.getRetryCount());
//	        System.out.println(paymentProperties.getTimeOut());
//	}
	
}
