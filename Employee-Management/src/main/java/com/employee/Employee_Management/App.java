package com.employee.Employee_Management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {"com.employee_management","model","controller"})
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

}