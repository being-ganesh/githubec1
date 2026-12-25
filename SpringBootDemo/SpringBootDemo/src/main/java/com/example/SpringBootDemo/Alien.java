package com.example.SpringBootDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component //Adding annotations to create object
public class Alien {
    @Autowired
    Laptop lap;
    public void code(){
        lap.compile();
//        System.out.println("Coding");
    }
}
