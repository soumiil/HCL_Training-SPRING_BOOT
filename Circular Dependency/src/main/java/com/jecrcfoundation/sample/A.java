package com.jecrcfoundation.sample;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component
public class A {
    private B b;

    public A(@Lazy B b) {
        System.out.println("A created");
        this.b = b;
    }

//    public A() {
//        System.out.println("A created!");
//        this.b = new B();
//    }
}
