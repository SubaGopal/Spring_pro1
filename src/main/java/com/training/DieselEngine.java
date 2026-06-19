package com.training;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DieselEngine implements Engine{
    @Override
    public void run() {
        System.out.println("diseslEngine is nunning......");
    }
}
