package com.jsp.valueinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Bank {
	@Value(value="101") //static
	private int id;
	
	@Value(value="SBI")
	private String name;
	
	@Value(value="pune")
	private String location;

	@Override
	public String toString() {
		return "Bank [id=" + id + ", name=" + name + ", location=" + location + "]";
	}
	
	

}
