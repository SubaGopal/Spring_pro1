package com.training.service;

import com.training.NotificatioinService;
import com.training.model.Student;
import com.training.repository.StudentRepositoty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentRepositoty studentRepositoty;
    @Autowired
    NotificatioinService notificationService;
    public  void registerStudent(Student student){
        studentRepositoty.save(student);
    }
}
