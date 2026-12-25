package com.analyst.studentdatamgt;

public class Student {
	
	private int id;
	private String name;
	private String gmail;
	private  int age;
	
	public Student() {
		super();
	}

	public Student(String name, String gmail, int age) {
		super();
		this.name = name;
		this.gmail = gmail;
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
 
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGmail() {
		return gmail;
	}
	public void setGmail(String gmail) {
		this.gmail = gmail;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", gmail=" + gmail + ", age=" + age + "]";
	}

}
