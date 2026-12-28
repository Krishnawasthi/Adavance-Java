package com.student.data.mgt.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.student.data.mgt.model.BooleanToStirngConverter;
import com.student.data.mgt.model.StudentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Transient;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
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
	private String email;      
	/*insertable : Determines whether Hibernate includes the column in SQL INSERT statements.
	 * if insertable : false mean not included
	 *  
	 * updatable: Determines whether Hibernate includes the column in SQL UPDATE statements.
	 *  if updatable : can not not participate in the inclusion
	 *  */		                      
			
	@Column(precision = 5, scale = 2 )
	private BigDecimal percentage;
	private LocalDate dateOfBirth;
	
	@Enumerated(EnumType.STRING)
	private StudentStatus status;
	//You can make enumerated so that you can get the enum from the different class
	
	@Lob
	private String studentDiscription;
	//Lob tell that this field carries a large dataset in terms of length
	
	@Transient //this tells this field only will be in the entity field it wont take place in database column
	private String displayName;
	
	@Convert(converter = BooleanToStirngConverter.class)
	private Boolean isMonitor;
	private LocalDateTime createdAt;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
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
	public BigDecimal getPercentage() {
		return percentage;
	}
	public void setPercentage(BigDecimal percentage) {
		this.percentage = percentage;
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public StudentStatus getStatus() {
		return status;
	}
	public void setStatus(StudentStatus status) {
		this.status = status;
	}
	public String getStudentDiscription() {
		return studentDiscription;
	}
	public void setStudentDiscription(String studentDiscription) {
		this.studentDiscription = studentDiscription;
	}
	public String getDisplayName() {
		return displayName;
	}
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	public Boolean getIsMonitor() {
		return isMonitor;
	}
	public void setIsMonitor(Boolean isMonitor) {
		this.isMonitor = isMonitor;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Student(Long id, 
			String name, 
			int age,
			String email,
			BigDecimal percentage, 
			LocalDate dateOfBirth,
			StudentStatus status,
			String studentDiscription, 
			String displayName, 
			Boolean isMonitor,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.email = email;
		this.percentage = percentage;
		this.dateOfBirth = dateOfBirth;
		this.status = status;
		this.studentDiscription = studentDiscription;
		this.displayName = displayName;
		this.isMonitor = isMonitor;
		this.createdAt = createdAt;
	}
	
	public Student() {
	    super();
	}

}
