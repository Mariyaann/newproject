package com.qis.newsringproject;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import org.springframework.stereotype.Component;

@Component
@Aspect
@EnableAspectJAutoProxy
public class EmployeeCRUDAspect {
	
	@Before("execution(* com.qis.newsringproject.EmployeeManager.call(..))")
	
	public void beforelog() {
		System.out.println("Manager is about to call");
	}
	@After("execution(*  call(..))")
	
	public void afterlog() {
		System.out.println("Manager is ready to call the next employee");
		
	}

}
