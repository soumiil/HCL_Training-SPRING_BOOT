package com.jecrc.basic2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Basic2Application {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        Alien obj = (Alien) context.getBean("alien");
        obj.code();

        Calculator calci = (Calculator) context.getBean("calculator");
        calci.sum(10,20);

        Laptop lap = (Laptop) context.getBean("laptop");
        Laptop lap1 = (Laptop) context.getBean("laptop");
    }

}
