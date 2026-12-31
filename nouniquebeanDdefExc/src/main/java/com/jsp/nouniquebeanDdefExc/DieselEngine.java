package com.jsp.nouniquebeanDdefExc;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value="Diesel")
@Primary
public class DieselEngine implements Engine {

	@Override
	public void start() {
		System.out.println("Used Diesel Engine...");
		
	}

}
