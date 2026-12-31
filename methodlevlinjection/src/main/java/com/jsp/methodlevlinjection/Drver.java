package com.jsp.methodlevlinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Drver {
	public static void main(String[] args) {
		
		ApplicationContext ac=new AnnotationConfigApplicationContext(Config.class);
		Employee e = ac.getBean(Employee.class);
		System.out.println(e);
		
	}

}
