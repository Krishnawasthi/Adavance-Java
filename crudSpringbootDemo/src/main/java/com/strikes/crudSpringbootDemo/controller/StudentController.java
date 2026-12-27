package com.strikes.crudSpringbootDemo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.strikes.crudSpringbootDemo.entity.StudentEntity;
import com.strikes.crudSpringbootDemo.service.StudentService;

@RestController
@RequestMapping("apis/student")
public class StudentController {
	
	
	private StudentService studentService;
	
	@Autowired
	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

    //create student 
	@PostMapping("create")
	public ResponseEntity<StudentEntity> createStudent(@RequestBody  StudentEntity studentEntity) {
     
	 StudentEntity createdStudent = studentService.createStudent(studentEntity);  
	
      return ResponseEntity.status(201).body(createdStudent);// way of returning directly passing status code
	//return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent); 
	}
	
	
	//get student by id 
	@GetMapping("get/{id}")
	public ResponseEntity<StudentEntity> getStudentById(@PathVariable long id) {
		
		StudentEntity getStudent = studentService.getStudentBYId(id);
		
		if(getStudent == null) {
			
			 return ResponseEntity.notFound().build();
		}else {
			
			 return ResponseEntity.ok(getStudent);
			          // return ResponseEntity.status(200).body(getStudent);
			 
		}
	
	}
	
	//get all students 
	@GetMapping("getAll")
	public ResponseEntity<List<StudentEntity>> getAll(){
		
		List<StudentEntity> getAllStudent = studentService.getAll();
		if(getAllStudent.isEmpty()) {
			
			return ResponseEntity.notFound().build();
			
		}else {
			
	     return ResponseEntity.ok(getAllStudent);
	     
		}
		
	}
	
	//update student by id
	
	@PutMapping("update/{id}")
	public ResponseEntity<StudentEntity> updateStudent(@PathVariable long id, @RequestBody StudentEntity studentEntity){
		
		StudentEntity updatedStudent = studentService.updateStudent(id, studentEntity);
		
		if(studentEntity == null) {
			
			
			
			return ResponseEntity.notFound().build();
					
		}
		
		return ResponseEntity.ok(updatedStudent);
	}
	
	//delete element 
	
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteStudentById(@PathVariable long id) {
		
		boolean deleteStudent = studentService.deleteStudentById(id);
		
		if(!deleteStudent) {
			
			 return ResponseEntity.notFound().build();
		}else {
			
			 return ResponseEntity.ok("record deleted");
			          // return ResponseEntity.status(200).body(getStudent);
			 
		}
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
