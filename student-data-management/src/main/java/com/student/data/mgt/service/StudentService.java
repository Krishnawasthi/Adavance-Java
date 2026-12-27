package com.student.data.mgt.service;

import org.springframework.stereotype.Service;

import com.student.data.mgt.entity.Student;
import com.student.data.mgt.repository.StudentRepo;

import jakarta.transaction.Transactional;

@Service
public class StudentService {
	
	private StudentRepo studentRepo;
	
	
	public StudentService(StudentRepo studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}

   @Transactional 
	public void createStudent(Student studentReq) {  
		
		  studentRepo.save(studentReq);		
		
	}
   //get student by id 
   @Transactional 
   public Student getStudentById(long id) {
	   
	  Student student =  studentRepo.findById(id);
	  
	  if(student == null) {
	   return null;
	  }
	  return student;
   }
   
   //update student service
   @Transactional
  public void  updateStudent(Student studentReq, long id) {
	  
	  Student student =  studentRepo.findById(id);
	      if(student == null) {
	    	  
	    	  throw new RuntimeException("student not found");
	    	 
	      }
	  student.setName(studentReq.getName());
	  student.setAge(studentReq.getAge());
	  student.setEmail(studentReq.getEmail());
	  
	  
	  studentRepo.save(student);
  }
   
	//delete student by id 
   @Transactional 
   public void deleteStudent(long id) {
	   
	   Student student =  studentRepo.findById(id);
	    
	  if(student == null) {
		  
		  throw new RuntimeException("student not found");
		  
	  }
	  
	    studentRepo.deleteStudent(student);
	  
	 
   }

}
