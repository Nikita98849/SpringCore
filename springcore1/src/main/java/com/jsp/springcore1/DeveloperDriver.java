package com.jsp.springcore1;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;


public class DeveloperDriver {

	public static void main(String[] args) {
		
		
		Resource resource=new ClassPathResource("config.xml");
		
		BeanFactory bf=new XmlBeanFactory(resource);
		bf.getBean(Developer.class);
		bf.getBean(Employee.class);
//		System.out.println(bf.getClass().getName());
		
	}
}
