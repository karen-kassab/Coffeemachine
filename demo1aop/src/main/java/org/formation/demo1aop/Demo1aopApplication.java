package org.formation.demo1aop;

import org.formation.demo1aop.model.Performance;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Demo1aopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Demo1aopApplication.class, args);
        Performance concert = context.getBean("concert", Performance.class);
        concert.perform();
    }

}
