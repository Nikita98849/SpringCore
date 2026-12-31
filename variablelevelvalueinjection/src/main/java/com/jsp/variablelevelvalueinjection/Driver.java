package com.jsp.variablelevelvalueinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		
		ApplicationContext ac=new AnnotationConfigApplicationContext(Config.class);
		Laptop l = ac.getBean(Laptop.class);
		System.out.println(l);
	}

}
