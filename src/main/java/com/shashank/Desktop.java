package com.shashank;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component()
//@Component("the_desktop")
public class Desktop implements Computer{
    public Desktop(){
        System.out.println("We have got a desktop!!");
    }
    @Override
    public void on(){
        System.out.println("Desktop has started.");
    }
}
