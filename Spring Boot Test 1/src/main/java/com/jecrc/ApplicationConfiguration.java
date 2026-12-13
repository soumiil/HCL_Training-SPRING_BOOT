package com.jecrc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan("com.jecrc")
public class ApplicationConfiguration {

    @Bean
    public UserService getUserBean() {
        return new UserService();
    }

}
