package com.training;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class ElectricEngine implements Engine{
    @Override
    public void run() {
        System.out.println("Electricl engine is running");
    }
}
