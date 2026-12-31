package com.jsp.settermethodlevelId;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Phone {
	
	private SimCard simcard;
	
	public void call(String type)
	{
		simcard.type(type);
		System.out.println("Ringing...");
	}

	
	public SimCard getCard() {
		return simcard;
	}

	@Autowired
	public void setCard(SimCard simcard) {
		
		System.out.println("Setter method called for..");
		this.simcard = simcard;
	}
	
	

}
