package com.shashank;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
// @Component tells spring to manage this class


@Component
//@Primary
//@Scope("prototype")
public class Laptop implements Computer{
    public Laptop(){
        System.out.println("We have got a new Laptop!!");
    }
    @Override
    public void on(){
        System.out.println("Laptop has started.");
    }
}
