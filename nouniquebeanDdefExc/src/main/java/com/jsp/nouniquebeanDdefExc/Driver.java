package com.jsp.nouniquebeanDdefExc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		
		ApplicationContext ap=new AnnotationConfigApplicationContext(Config.class);
		Car c = ap.getBean(Car.class);
		c.move();
	}

}
