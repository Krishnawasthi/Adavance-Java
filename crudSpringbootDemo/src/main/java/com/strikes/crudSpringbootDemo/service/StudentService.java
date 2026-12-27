package com.strikes.crudSpringbootDemo.service;

import java.util.List;
import java.util.Optional;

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
		
		
		StudentEntity studentRes =  studentRepository.save(studentReq);
	
		return studentRes;
		
	}
	
	public StudentEntity getStudentBYId(long id) {
		
		Optional<StudentEntity> studentRes =  studentRepository.findById(id);
		
		if(studentRes.isPresent()) {
			
			return studentRes.get();
		}
		else {
			return null;
		
		}
	}
	
	//get all student
	public List<StudentEntity> getAll() {
		
		List<StudentEntity> studentList =   studentRepository.findAll();
		
		return studentList;
		
	}
	
	public StudentEntity updateStudent(long id , StudentEntity studentEntity) {
		
		Optional<StudentEntity> idExist =  studentRepository.findById(id);
		if(idExist.isEmpty()) {
			
			return null;
		}else {
			StudentEntity saveToDb = idExist.get();
            	saveToDb.setName(studentEntity.getName());
            	saveToDb.setAge(studentEntity.getAge());
            	saveToDb.setBloodGroup(studentEntity.getBloodGroup());
            	saveToDb.setRollNo(studentEntity.getRollNo());
			
			return studentRepository.save(saveToDb);
			
		}
		
	}
	
	//delete student
	
	public boolean deleteStudentById(long id) {
		
		boolean isStudent = studentRepository.existsById(id);
		 
		if(isStudent) {
			
			studentRepository.deleteById(id);	
			return true;
		
		}else {
		
		return false;
		
		}
	}

}
