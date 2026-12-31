package com.jsp.variableleveldependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	@Autowired
	private Engine eng; //java.lang.NullPointerException
	// Engine eng=new Engine();
	public void move()
	{
		eng.start();
		System.out.println("Car started moving...");
	}
	

}
