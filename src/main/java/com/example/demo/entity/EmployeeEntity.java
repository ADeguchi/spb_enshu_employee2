package com.example.demo.entity;

import jakarta.validation.constraints.Size;

public class EmployeeEntity {

	private int employeeId;
	@Size(max=20)
	private String employeeName;
	private String departmentName;
	@Size(max=30)
	private String mailAddress;
	
	//部署IDを追加
	private int departmentId;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getMailAddress() {
		return mailAddress;
	}

	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}
	
	public int getDepartmentId() {
		return departmentId;
	}
	
	public void setDepartmentId (int departmentId) {
		this.departmentId = departmentId;
	}
}