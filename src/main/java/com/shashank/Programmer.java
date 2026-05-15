package com.shashank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Programmer {
    @Value("1")
     private int temp;
     // writing auto wire is field injection
//     @Autowired
//     @Qualifier("the_desktop")
     private Computer computer;

     public Programmer(){
        System.out.println("Programmer is ready!!");
    }
    // constructor injection
//    @Autowired
    public Programmer(Computer computer){
         this.temp=temp;
         this.computer = computer;
    }
    public void setTemp(int temp){
         this.temp=temp;
    }
    public int getTemp(){
         return this.temp;
    }
    public Computer getComputer(){
         return this.computer;
    }
    // setter injection
    @Autowired
    @Qualifier("desktop")
    public void setComputer(Computer computer){
         this.computer=computer;
    }
    public void code(){
        computer.on();
        System.out.println("Written code successfully!!");
    }
}
