package com.jsp.variablelevelvalueinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Laptop {
	
	@Value(value="${lap.name}")
	String name;
	
	@Value(value="${lap.color")
	String color;
	@Override
	public String toString() {
		return "Laptop [name=" + name + " color=" + color + "]";
	}
	

}
