package com.jecrc.basicLecture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BasicsApplication {

	public static void main(String[] args) {
		ApplicationContext context  = SpringApplication.run(BasicsApplication.class, args);

		Alien obj = context.getBean(Alien.class);
		obj.code();
	}

}
