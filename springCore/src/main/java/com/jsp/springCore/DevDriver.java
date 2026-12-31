package com.jsp.springCore;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class DevDriver {
	public static void main(String[] args) {
		
		
		Resource resource=new ClassPathResource("config.xml");
		BeanFactory bf=new XmlBeanFactory(resource);
		bf.getBean("Developer.class");
	}

}
