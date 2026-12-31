package com.jsp.variableleveldependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;


public class Driver {

	public static void main(String[] args) {
		
	    ApplicationContext ac=new AnnotationConfigApplicationContext(MyConfig.class);
	      Car c = ac.getBean(Car.class);
	      c.move();    //java.lang.NullPointerException 
	      
		

	}

}
