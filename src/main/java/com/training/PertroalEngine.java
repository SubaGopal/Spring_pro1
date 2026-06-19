package com.training;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class PertroalEngine implements Engine {
    @Override
    public void run() {
        System.out.println("pertroal engine is running");
    }
}
