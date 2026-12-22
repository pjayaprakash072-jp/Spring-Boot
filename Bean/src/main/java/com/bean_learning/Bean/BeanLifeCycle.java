package com.bean_learning.Bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


@Component
public class BeanLifeCycle {
  BeanExample beanex;
  // Bean creation + Dependency injection.
  @Autowired
  BeanLifeCycle(BeanExample beanex){
    this.beanex = beanex;
    System.out.println("1. Bean is created.");
  }
  // Runs after dependency injection
  @PostConstruct
  public  void init(){
    System.out.println("2. Bean initialized.");
  }
  // Business logic.
  public void hiGreeting(){
    beanex.sayHi();
  }
  // Runs before bean destroys.
  @PreDestroy
  public  void destroying(){
    System.out.println("4. Bean Destroyed.");
  }
}
/*
  - @PostConstruct :-  Executes after dependency injection and before the bean is ready for use.
  - @PreDestroy    :- Executes before Spring destroys the bean.
  - @Autowired tells Spring to automatically find the required bean and inject it into another bean.
*/

/*
Explaining Dependency injection here.
1. BeanLifyCyele depends on the BeanExample because it needs its object to call sayHi();
2. Sprig creates and manages the BeanExample object.
3. Spring provides that object to BeanLifeCycle through its Constructor.
4. This process is called the "Dependency Injection"
 */