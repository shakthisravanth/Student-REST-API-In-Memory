package com.service;

import com.model.Student;
import com.repository.StudentRepository;

import java.util.List;

public class StudentService {

		private StudentRepository repository = new StudentRepository();

		public List<Student> getAllStudents() {
				return repository.findAll();
		}

		public void addStudent(Student student) {
			repository.save(student);
		}

        // complete the logic to get the student by id with repository layer
}