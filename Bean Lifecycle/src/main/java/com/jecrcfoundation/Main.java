package com.jecrcfoundation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        ConfigurableApplicationContext conte xt = new AnnotationConfigApplicationContext(AppConfig.class);

//        OrderService orderService = context.getBean(OrderService.class);
//        orderService.placeOrder();

//        String stringBean = context.getBean(String.class);
//        System.out.println(stringBean);
//
//        Integer intBean = context.getBean(Integer.class);
//        System.out.println(intBean);
//
//        AppConfig obj = context.getBean(AppConfig.class);
//        obj.demo();

        CartService cartService = context.getBean(CartService.class);
        System.out.println(cartService.getValue(1));
//        context.close();

    }
}

/**
 * The Spring bean lifecycle referes to exact sequence of phases a bean goes
 * through from the moment it is loaded and instatiated by ioc container until
 * completely destroyed.
 *
 * Steps:
 * 1. Load and instantiate
 * 2. Populate properties
 * 3. Awake hooks
 * 4. Initialization
 * 5. Destruction
 *
 * Phases:
 * 1. Load
 *      a. Load bean definition
 *      b. Bean instantiation
 *      c. populate properties
 * 2. Awake Callbacks
 *      a. BeanNameAware
 *      b. BeanFactoryAware
 *      c. ApplicationContextAware
 * 3. Initialization
 *      a. @PostConstruct
 *      b. InitializingBean
 *      c. Custom init method
 * 4. Destruction
 *      a. @PreDestroy
 *      b. Custom destroy method
 *
 *
 * IOC Container starts
 * Reads configurations
 * Read Bean definitions
 * Instantiate objects
 * Dependencies are injected
 */