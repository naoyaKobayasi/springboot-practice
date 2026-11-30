package com.example.roster.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service 
public class EveningGreetingService implements GreetingService {

    @Override 
    public String greet(String name) {
        return "こんばんは、" + name + "さん";
    }
}
