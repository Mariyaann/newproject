package com.qis.newsringproject;

import java.sql.Date;

import org.springframework.stereotype.Service;
@Service
public class EmployeeManager {
	
	public void call(EmployeeDTO dto) {
		System.out.println("manager is calling"+dto.getEmpName());
	}

}
