package com.example.employee.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="employee")
public class Employee {
	
	@Id
	private int id;
	private String name;
	private String email;
	private int age;
	
	public void setId(int id) {
		this.id=id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setEmail(String email) {
		this.email=email;
	}
	
	public void setAge(int age) {
		this.age=age;
	}

	public int getId() {
		return id;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public Employee() {
		
	}
	
	public Employee(int id, String name, String email, int age) {
		this.id=id;
		this.name=name;
		this.email=email;
		this.age=age;
	}
	
	public String tostring() {
		return "id : " + id + "name : " + name + "email : " + email + "age : " + age;
	}
}
