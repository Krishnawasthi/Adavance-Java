package com.student.data.mgt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "student_name",
			nullable = false,
			length = 100
			)
	private String name;
	
	@Column(
			nullable = false
			)
	
	private int age;
	@Column(unique = true,
			nullable = false,
			length = 150,
			insertable = true,
			updatable = true
               )
			        
	/*insertable : Determines whether Hibernate includes the column in SQL INSERT statements.
	 * if insertable : false mean not included
	 *  
	 * updatable: Determines whether Hibernate includes the column in SQL UPDATE statements.
	 *  if updatable : can not not participate in the inclusion
	 *  */		                      
			
		
	private String email;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	

}
