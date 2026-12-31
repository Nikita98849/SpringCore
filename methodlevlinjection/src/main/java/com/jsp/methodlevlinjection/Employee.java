package com.jsp.methodlevlinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	int id;	
	String name;
	int age;
	double sal;
	
	    @Value(value="${emp.id}")
		public void setId(int id) {
			this.id = id;
		}
	
	    @Value(value="${emp.name}")
		public void setName(String name) {
			this.name = name;
		}
	
	    @Value(value="${emp.age}")
		public void setAge(int age) {
			this.age = age;
		}
	
	    @Value(value="${emp.sal}")
		public void setSal(double sal) {
			this.sal = sal;
		}


		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", sal=" + sal + "]";
		}
	
}
