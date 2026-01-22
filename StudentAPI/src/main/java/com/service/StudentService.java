package com.service;

import com.model.Student;
import com.repository.StudentRepository;

import java.util.List;

public class StudentService {

		private StudentRepository repository = new StudentRepository();

		public List<Student> getAllStudents() {
				return repository.findAll();
		}

        // add the logic of adding a new student with repository layer
}