package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMPLOYEE_DTLS")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EMPLOYEE_ID")
	private int id;
	
	@Column(name = "EMPLOYEE_NAME")
	private String name;
	
	@Column(name = "EMPLOYEE_DESIGNATION")
	private String designation;
	
	@Column(name = "EMPLOYEE_YEARSOFEXPERIENCE")
	private int yearsofExp;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int id, String name, String designation, int yearsofExp) {
		super();
		this.id = id;
		this.name = name;
		this.designation = designation;
		this.yearsofExp = yearsofExp;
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

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getYearsofExp() {
		return yearsofExp;
	}

	public void setYearsofExp(int yearsofExp) {
		this.yearsofExp = yearsofExp;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", designation=" + designation + ", yearsofExp=" + yearsofExp
				+ "]";
	}

}
