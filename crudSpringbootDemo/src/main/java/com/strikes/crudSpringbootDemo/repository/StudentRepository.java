package com.strikes.crudSpringbootDemo.repository;

import org.springframework.stereotype.Repository;

import com.strikes.crudSpringbootDemo.entity.StudentEntity;

@Repository
public class StudentRepository {
	
	public StudentEntity saveStudent(StudentEntity studentEntity) {
		
		System.out.println("inside the repository body");
		//save to db
		
		StudentEntity s1 = new StudentEntity();
		s1.setName("krishna");
		s1.setAge(23);
		s1.setBloodGroup("b+");
		s1.setRollNo(124);
		return s1;
		
	}

}
