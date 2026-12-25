package com.dataanalyst.hospitalmgt.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.dataanalyst.hospitalmgt.system.patient.Patient;

public class HopspitalRepo {
  
	String url = "jdbc:mysql://localhost:3306/hospitalmgt";
	String userName = "root";
	String password = "2270";
	
	public void addPatient(Patient patient) {
	
	
	try {
		Connection connection = DriverManager.getConnection(url, userName, password);
		System.out.println("connection created successfully");
		
		String query = "INSERT INTO hospital_data(name, age , mobile_number, amount)" + 
		"VALUES(? , ? , ? ,? ";
		
		PreparedStatement ps = connection.prepareStatement(query);
		    ps.setString(1, patient.getPatientName());
		    ps.setInt(2, patient.getAge());
		    ps.setString(3, patient.getMobileNumber());
		    ps.setDouble(4, patient.getAmount());
		
	   int rowAffected =	   ps.executeUpdate();
		 if(rowAffected == 1) {
			 
			 System.out.println("insert sucessful!!!");
		 }
		 else {
			 
			 System.out.println("insert failed");
		 }
		 connection.close();
		
		 
		
	} catch (SQLException e) {
		System.out.println("connection failed");
		e.printStackTrace();
		
	    }
	}
	
	
	public void updatePatient(Patient patient , int id) {
		
		
		try {
		Connection connection = DriverManager.getConnection(url, userName, password);
		System.out.println("connection created successfully");
		
		String query = "UPDATE hospital_data SET name = ?, age = ?, mobile_number = ? , amount = ? where patientId = ?" ;
		
		
		PreparedStatement ps = connection.prepareStatement(query);
		    ps.setString(1, patient.getPatientName());
		    ps.setInt(2, patient.getAge());
		    ps.setString(3, patient.getMobileNumber());
		    ps.setDouble(4, patient.getAmount());
		    ps.setInt(5, id);
		
	   int rowAffected =	   ps.executeUpdate();
		 if(rowAffected == 1) {
			 
			 System.out.println("update sucessful!!!");
		 }
		 else {
			 
			 System.out.println("update failed");
		 }
		 connection.close();
		
		
		
	}
		catch (SQLException e) {
		System.out.println("connection failed");
		e.printStackTrace();
		
	    }
	}
}
