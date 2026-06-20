package com.training.repository;

import com.training.model.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepositoty {
    public  void  save(Student student){
        System.out.println(student.getName());
    }
}
