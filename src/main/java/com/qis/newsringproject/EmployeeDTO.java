package com.qis.newsringproject;

import java.sql.Date;

import org.springframework.stereotype.Component;
@Component
public class EmployeeDTO {

		
		private int empId;
		private String empName;
		private String empDepartment;
		private int Salary;
		private Date HireDate;
		public int getEmpId() {
			return empId;
		}
		public void setEmpId(int empId) {
			this.empId = empId;
		}
		public String getEmpName() {
			return empName;
		}
		public void setEmpName(String empName) {
			this.empName = empName;
		}
		public String getEmpDepartment() {
			return empDepartment;
		}
		public void setEmpDepartment(String empDepartment) {
			this.empDepartment = empDepartment;
		}
		public int getSalary() {
			return Salary;
		}
		public void setSalary(int salary) {
			Salary = salary;
		}
		public Date getHireDate() {
			return HireDate;
		}
		public void setHireDate(Date hireDate) {
			HireDate = hireDate;
		}
	
		public EmployeeDTO(int empId, String empName, String empDepartment, int salary, Date hireDate, int manager_id) {
			super();
			this.empId = empId;
			this.empName = empName;
			this.empDepartment = empDepartment;
			Salary = salary;
			HireDate = hireDate;
		}
		
		public EmployeeDTO (int empId, String empName, String empDepartment, int salary, Date localDate) {
			super();
			this.empId = empId;
			this.empName = empName;
			this.empDepartment = empDepartment;
			Salary = salary;
			HireDate = localDate;
		}
		
		public EmployeeDTO() {
			super();
		}
		@Override
		public String toString() {
			return "User [empId=" + empId + ", empName=" + empName + ", empDepartment=" + empDepartment + ", Salary="
					+ Salary + ", HireDate=" + HireDate +  "]";
		}
		

	}
