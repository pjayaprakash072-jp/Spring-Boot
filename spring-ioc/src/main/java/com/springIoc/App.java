package com.springIoc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("jp-spring-beans.xml");
        Dev devObj =(Dev) context.getBean("dev");
        devObj.build();

    }
}
