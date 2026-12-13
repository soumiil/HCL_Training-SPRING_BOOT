package com.jecrc.basicLecture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    private final Desktop dpp;
    private final Laptop lpp;

    @Autowired
    public Alien(Desktop dpp, Laptop lpp) {
        this.dpp = dpp;
        this.lpp = lpp;
    }

    public void code() {
        System.out.println("Hello from alien");
        dpp.code1();
        lpp.code1();
    }
}
