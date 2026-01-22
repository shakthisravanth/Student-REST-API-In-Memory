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

		public Student getStudentById(int id) {
			return repository.findById(id);
		}

		public boolean deleteStudentById(int id) {
			return repository.deleteById(id);
		}

        // implement the logic to update a student by id with service layer
		
}