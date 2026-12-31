package com.jsp.nouniquebeanDdefExc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car
{
	@Autowired            //org.springframework.beans.factory.NoUniqueBeanDefinitionException: 
	@Qualifier(value="Petrol")
	Engine engine;
	
	public void move()
	{
		engine.start();
		System.out.println("Car started moving...");
	}

}
