package com.payment.gateway;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("payment-property")
public class PaymentAppilicationProperties {
  
	private String type;
	private int retryCount;
	private boolean isEnablePayment;
	private int timeOut;
	
	public boolean isEnablePayment() {
		return isEnablePayment;
	}
	public void setEnablePayment(boolean enablePayment) {
		this.isEnablePayment = enablePayment;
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
	
	public int getTimeOut() {
		return timeOut;
	}
	public void setTimeOut(int timeOut) {
		this.timeOut = timeOut;
	}
	
	
	
	
}
