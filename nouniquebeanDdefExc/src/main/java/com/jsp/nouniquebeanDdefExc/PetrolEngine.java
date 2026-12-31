package com.jsp.nouniquebeanDdefExc;

import org.springframework.stereotype.Component;

@Component(value="Petrol")
//@Primary
public class PetrolEngine implements Engine {

	@Override
	public void start() {
		System.out.println(" Used Pertrol Engine...");
		
	}

}
