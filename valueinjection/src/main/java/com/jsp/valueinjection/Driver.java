package com.jsp.valueinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		
		ApplicationContext ap=new AnnotationConfigApplicationContext(MyConfig.class);
		Bank b = ap.getBean(Bank.class);
		System.out.println(b);
	}

}
