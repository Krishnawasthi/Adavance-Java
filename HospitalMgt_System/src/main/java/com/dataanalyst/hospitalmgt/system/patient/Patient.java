package com.dataanalyst.hospitalmgt.system.patient;

public class Patient {
	
	private int id;
	private String patientName;
	private int age;
	private String mobileNumber;
	private double amount;

	
	public Patient() {
		super();
	}
	public Patient(String patientName, int age, String mobileNumber, double amount) {
		super();
		this.patientName = patientName;
		this.age = age;
		this.mobileNumber = mobileNumber;
		this.amount = amount;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	
	public Patient(double amount) {
		super();
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "Patient [id=" + id + ", patientName=" + patientName + ", age=" + age + ", mobileNumber=" + mobileNumber
				+ ", amount=" + amount + "]";
	}
	
}
