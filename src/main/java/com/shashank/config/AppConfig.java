package com.shashank.config;

import com.shashank.Computer;
import com.shashank.Desktop;
import com.shashank.Laptop;
import com.shashank.Programmer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.shashank")
public class AppConfig {
//    @Bean
//    @Scope("prototype")
//    public Desktop desktop(){
//        return new Desktop();
//    }
//    @Bean
//    @Primary
//    public Laptop laptop(){
//        return new Laptop();
//    }
//    @Bean
//    @Bean(name={"worker","developer","employee"})
//    public Programmer programmer(){
//    for solving 2 qualifying bean problem we can either use qualifier or primary annotation
//    public Programmer programmer(@Autowired @Qualifier("laptop") Computer computer){
//    public Programmer programmer(@Autowired Computer computer){
//        Programmer programmer = new Programmer();
//        programmer.setTemp(23);
        // this is kind of manual wiring
//        programmer.setComputer(laptop());
//        programmer.setComputer(computer);
//        return programmer;
//        return new Programmer();
//    }
}
