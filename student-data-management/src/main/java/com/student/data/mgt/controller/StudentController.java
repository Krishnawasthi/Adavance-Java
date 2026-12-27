package com.student.data.mgt.controller;

import java.net.ResponseCache;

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
import org.springframework.web.bind.annotation.RestController;

import com.student.data.mgt.entity.Student;
import com.student.data.mgt.service.StudentService;

@RestController
@RequestMapping("apis/students")
public class StudentController {

	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

	@PostMapping("create")
	public ResponseEntity<String> createStudent(@RequestBody Student studentReq) {
		studentService.createStudent(studentReq);
		return ResponseEntity.ok("data saved");

	}

	// get student by id

	@GetMapping("get/{id}")
	public ResponseEntity<Student> getStudent(@PathVariable long id) {
		Student student = studentService.getStudentById(id);

		if (student == null) {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(student);

	}
	// update student student by id

		@PutMapping("update/{id}")
		public ResponseEntity<String> updateStudent(@RequestBody Student student,@PathVariable long id) {
			 studentService.updateStudent(student, id);

			if (student == null) {

				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
			return ResponseEntity.ok("update successful");

		}
	
	

// delete student 

	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable long id) {
		studentService.deleteStudent(id);

		return ResponseEntity.ok().body("student deleted");

	}

}
