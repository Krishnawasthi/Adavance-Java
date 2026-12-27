package com.strikes.crudSpringbootDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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


	@PostMapping("create")
	public ResponseEntity<StudentEntity> createStudent(@RequestBody  StudentEntity studentEntity) {
     System.out.println("inside thestudent controller ..................controller");
	 StudentEntity createdStudent = studentService.createStudent(studentEntity);  
	 System.out.println("exit from student controller ..................controller");
      return ResponseEntity.status(201).body(createdStudent);// way of returning directly passing status code
	//return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent); 
	}

}
