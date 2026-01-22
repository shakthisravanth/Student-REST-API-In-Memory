package com.controller;

import com.model.Student;
import com.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;


import java.util.List;

@RestController
public class StudentController {

    private StudentService service = new StudentService();

    @GetMapping("/students")
    public List<Student> getStudents() {
        return service.getAllStudents();
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {
        service.addStudent(student);
        return "Student added successfully";
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }  
    
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {

        boolean deleted = service.deleteStudentById(id);

        if (deleted) {
            return "Student deleted successfully";
        } else {
            return "Student not found";
        }
    }

    // add the mapping for the update student by id

}
