package com.analyst.studentdatamgt.student.repository;


import java.sql.Statement;

import com.analyst.studentdatamgt.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRepo {
	
	String url = "jdbc:mysql://localhost:3306/Student_Db";
	String userName = "root";
	String password = "2270";
	
	public void createStudent(Student student) {
		
		String query = "INSERT INTO student_data(name, gmail, age)" +
				 
			 "VALUES(?, ?, ?)";
		
	try(	Connection connection = DriverManager.getConnection(url, userName, password);
			
			PreparedStatement prepareStatement = connection.prepareStatement(query);	
			
			)
	{
		
	
	    System.out.println("conection successful");
	 		
	   
	 
	   prepareStatement.setString(1, student.getName());
	   prepareStatement.setString(2, student.getGmail());
	   prepareStatement.setInt(3, student.getAge());
	
        
	    int rowAffected =  prepareStatement.executeUpdate();
	    
	    if(rowAffected == 1) {
	    	
	    	System.out.println("update successful!");
	    }
	    else{
	    	
	    	System.out.println("update failed");
	       }		
	    
	     
	   }
	catch(SQLException e) {
		System.out.println("connection failed");
		e.printStackTrace();
	}
		
	
	
	}
	
public void updateStudent(Student  student, int id) {
	
	String sql = " UPDATE student_data set name = ?, gmail = ?, age = ? where id = ?" ; 
	
		try(Connection connection = DriverManager.getConnection(url, userName, password);
			
			PreparedStatement prepareStatement = connection.prepareStatement(sql);) {
			
			 System.out.println("conection successful");
			
			   prepareStatement.setString(1, student.getName());
			   prepareStatement.setString(2, student.getGmail());
			   prepareStatement.setInt(3, student.getAge());
			   prepareStatement.setInt(4, id);
			 
			int result = prepareStatement.executeUpdate();
			 if(result == 1) {
				 
				 System.out.println("update sucessful ");
			 }
			 else {
				 
				 System.out.println("update failed");
			 }
			 
		
	}
		catch(SQLException e) {
			System.out.println("connection failed");
			e.printStackTrace();
		}
			
			
		}


   public void getStudent() {
	   
	   String sql1 = " Select id, name, gmail, age from student_data";
	   try(Connection connection = DriverManager.getConnection(url, userName, password);
			
			PreparedStatement prepareStatement = connection.prepareStatement(sql1);) {
			
			
			
			 
			
		
			 //String sql1 = " Select * from student_data where id = 12 or id = 13";
			 //String sql1 = " Select * from student_data where id IN(12, 13, 11, 1)";
			
			try(ResultSet resultSet = prepareStatement.executeQuery()){
			
			// Read rows one by one
	        while (resultSet.next()) {

	            Student student = mapRow(resultSet);

	            System.out.println("ID: " + student.getId());
	            System.out.println("Name: " + student.getName());
	            System.out.println("Gmail: " + student.getGmail());
	            System.out.println("Age: " + student.getAge());

	            System.out.println("----------------");
	        }
			
			}
		  }
		       
	
		catch(SQLException e) {
			System.out.println("connection failed");
			e.printStackTrace();
		}
			
	   
   }
   
   
	   
	   
	   
   
public void getStudentById(int id) {
	   
	   String sql1 = " Select id, name, gmail, age from student_data"+ " where id = ?";
	   try(Connection connection = DriverManager.getConnection(url, userName, password);
			
			PreparedStatement prepareStatement = connection.prepareStatement(sql1);) {
			
			
			
			 
			
		
			 //String sql1 = " Select * from student_data where id = 12 or id = 13";
			 //String sql1 = " Select * from student_data where id IN(12, 13, 11, 1)";
			
		          prepareStatement.setInt(1, id);
			try(ResultSet resultSet = prepareStatement.executeQuery()){
				
				
			
			// Read rows one by one
	        while (resultSet.next()) {

	            Student student = mapRow(resultSet);

	            System.out.println("ID: " + student.getId());
	            System.out.println("Name: " + student.getName());
	            System.out.println("Gmail: " + student.getGmail());
	            System.out.println("Age: " + student.getAge());

	            System.out.println("----------------");
	        }
			
			}
		  }
		       
	
		catch(SQLException e) {
			System.out.println("connection failed");
			e.printStackTrace();
		}
			
	   
   }
   
   private Student mapRow(ResultSet resultSet) throws SQLException {
	   
	   Student student = new Student();
	   
	   student.setId(resultSet.getInt("id"));
	   student.setName(resultSet.getString("name"));
	   student.setGmail(resultSet.getString("gmail"));
	   student.setAge(resultSet.getInt("age"));
	   
	   return student;
	   
	   
	   
	   
   }
}

