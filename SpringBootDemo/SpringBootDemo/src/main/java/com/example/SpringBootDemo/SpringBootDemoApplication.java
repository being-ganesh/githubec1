package com.example.SpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.yaml.snakeyaml.events.AliasEvent;

@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);//creating ioc container
		//to create object by itself
//		Alien a = new Alien();a.code();
//		Laptop l =context.getBean(Laptop.class);
//		l.compile();
		Alien a =context.getBean(Alien.class);//allowing spring to create object by itself...
		a.code();




	}

}
