package com.jsp.variablelevelvalueinjection;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan
@PropertySource(value="classpath:appplication.properties")
public class Config {

}
