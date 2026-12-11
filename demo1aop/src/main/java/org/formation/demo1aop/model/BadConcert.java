package org.formation.demo1aop.model;

import org.springframework.stereotype.Component;

@Component
public class BadConcert implements Performance {
    @Override
    public void perform() {
        System.out.println("je risss ..");
        throw new RuntimeException("Arghh");
    }
}
