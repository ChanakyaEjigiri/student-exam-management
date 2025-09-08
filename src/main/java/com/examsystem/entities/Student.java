package com.examsystem.entities;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Student {
	
	public Student(String name, String sex, int age, String email, String password, LocalDateTime createdAt) {
		super();
		this.name = name;
		this.sex = sex;
		this.age=age;
		this.email = email;
		this.password = password;
		this.createdAt = createdAt;
	}
	private String name;
	private int age;
	private String sex;
	private String studentId;
	private String email;
	private String password;
	private LocalDateTime createdAt;
	private Map<String, String> error = new HashMap<String, String>();

	public void setError(Map<String, String> error) {
		this.error = error;
	}
	public Map<String,String> getError() {	
		return error;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age=age;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String registrationId) {
		this.studentId = registrationId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}



}
