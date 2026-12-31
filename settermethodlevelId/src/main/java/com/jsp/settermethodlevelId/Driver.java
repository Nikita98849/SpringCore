package com.jsp.settermethodlevelId;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		
		ApplicationContext ap=new AnnotationConfigApplicationContext(Config.class);
		Phone p = ap.getBean(Phone.class);
		p.call("JIO");
	}

}
