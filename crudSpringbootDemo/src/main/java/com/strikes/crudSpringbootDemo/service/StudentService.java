package com.strikes.crudSpringbootDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.strikes.crudSpringbootDemo.entity.StudentEntity;
import com.strikes.crudSpringbootDemo.repository.StudentRepository;

@Service
public class StudentService {
	
	
	private StudentRepository studentRepository;
	


	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}



	public StudentEntity createStudent(StudentEntity studentReq ){
		
		
		System.out.println("inside the student service ..................");
		StudentEntity studentRes =  studentRepository.saveStudent(studentReq);
		System.out.println("exit from student service ..................");
		return studentRes;
		
	}
	

}
