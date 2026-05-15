package com.shashank;

import com.shashank.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        Java based
        ApplicationContext cntx = new AnnotationConfigApplicationContext(AppConfig.class);
        // note - the default bean name is the name corresponding method, it gets override when we
        // explicitly provide names
//        Programmer programmer1 = cntx.getBean("worker",Programmer.class);
        Programmer programmer1 = cntx.getBean("programmer",Programmer.class);
        programmer1.setTemp(10);
        System.out.println("Your lucky number is "+programmer1.getTemp());
        programmer1.code();

//         singleton bean thus share same value of temp
//        Programmer programmer2 = cntx.getBean(Programmer.class);
//        System.out.println("Your lucky number is "+programmer2.getTemp());

//        Desktop desktop = cntx.getBean(Desktop.class);
//        Desktop desktop1 = (Desktop)cntx.getBean("desktop");
//        desktop1.on();
//
//        Desktop desktop2 = (Desktop)cntx.getBean("desktop");
//        desktop2.on();

        Programmer programmer2 = cntx.getBean(Programmer.class);
        System.out.println("Your lucky number is "+programmer2.getTemp());
    }
}
