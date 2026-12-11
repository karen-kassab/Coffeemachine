package org.formation.demo1aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class Audience {

    @Before("execution(* org.formation.demo1aop.model.Performance.perform(..))")
    public void silenceCellPhones() {
        System.out.println("=== Silence cell phones");
    }
}