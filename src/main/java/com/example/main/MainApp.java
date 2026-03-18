package com.example.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.model.Student;

public class MainApp {

    public static void main(String[] args) {

        // Load Spring Container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Bean
        Student student = (Student) context.getBean("student");

        // Display Data
        student.display();
    }
}