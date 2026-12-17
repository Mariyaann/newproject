package com.qis.newsringproject;

import java.sql.Date;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext app = new AnnotationConfigApplicationContext("com.qis.newsringproject");
        EmployeeManager em = app.getBean(EmployeeManager.class);
        Date date=new Date(30, 9, 25);
        EmployeeDTO emanger = new EmployeeDTO(1,"anjana","cs",30000,date);
        em.call(emanger);
    }
}
