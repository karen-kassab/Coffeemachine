package org.formation.demo1aop.model;

import org.springframework.stereotype.Component;

@Component
public class Concert implements Performance {
    @Override
    public void perform() {
        System.out.println("LA lalalala");
    }
}
