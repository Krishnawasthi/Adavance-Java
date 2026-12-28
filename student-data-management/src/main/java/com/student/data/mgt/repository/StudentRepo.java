package com.student.data.mgt.repository;

import org.springframework.stereotype.Repository;

import com.student.data.mgt.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
public class StudentRepo {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	//create student saving into the database 
	@Transactional
	public void  save(Student student ) {
		
		entityManager.persist(student);
	}
	//get student by id 
	@Transactional
	public Student findById(long id) {

		return entityManager.find(Student.class, id);
	}
	
	//delete student 
	@Transactional
	public void deleteStudent(Student student) {
		
		entityManager.remove(student);
		
	}
	

}
