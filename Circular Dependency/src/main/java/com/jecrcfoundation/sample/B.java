package com.jecrcfoundation.sample;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component
public class B {
    private A a;

    public B(A a) {
        System.out.println("B created");
        this.a = a;
    }

//    public B() {
//        System.out.println("B created!");
//        this.a = new A();
//    }
}
