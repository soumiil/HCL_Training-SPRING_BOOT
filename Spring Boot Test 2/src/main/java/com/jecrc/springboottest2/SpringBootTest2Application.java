package com.jecrc.springboottest2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.json.BasicJsonParser;
import org.springframework.boot.json.JsonParser;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootTest2Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBootTest2Application.class, args);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        UserService user = context.getBean(UserService.class);
    }

    @Bean
    public UserService getUserService() {
        return new UserService();
    }

    @Bean
    public JsonParser getJsonParserBean() {
        return new BasicJsonParser();
    }

}
