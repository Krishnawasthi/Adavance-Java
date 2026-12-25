package com.analyst.studentdatamgt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.analyst.studentdatamgt.student.repository.StudentRepo;

public class App 
{
    public static void main( String[] args ) {
    
    	StudentRepo repo = new StudentRepo();
    	
   // 	repo.createStudent(new Student("mohan","mohanh@gmail.com",54));
    	// repo.updateStudent(new Student("sneha","sneha@gmail.com",32), 12);
    	repo.getStudent();
    //repo.getStudentById(13);
    }
}
