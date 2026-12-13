package com.jecrcfoundation.event;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Hackathon implements Event{
    public String name = "Hackathon";
}
