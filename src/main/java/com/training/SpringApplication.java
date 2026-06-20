package com.training;

import com.training.model.Course;
import com.training.model.Student;
import com.training.service.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SpringApplication {
    public static void main(String[] args) {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService studentService=context.getBean(StudentService.class);
        Course course=context.getBean(Course.class);
        Student student=new Student(061,"Suba");
        studentService.registerStudent(student);
        System.out.println("course offered "+course.getCoursename());
    }
}