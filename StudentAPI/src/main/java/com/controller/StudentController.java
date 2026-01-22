package com.controller;

import com.model.Student;
import com.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    private StudentService service = new StudentService();

    @GetMapping("/students")
    public List<Student> getStudents() {
        return service.getAllStudents();
    }

    // add the logic of adding a new student with service layer
}
