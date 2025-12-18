package com.example.FourthSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FourthSpringApplication {

	public static void main(String[] args) {

		ApplicationContext ac = SpringApplication.run(FourthSpringApplication.class, args);
		Employee emp = ac.getBean(Employee.class);
		System.out.println(emp);
		System.out.println("Hello World!");
	}

}
