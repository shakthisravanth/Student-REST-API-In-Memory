package com.repository;

import com.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

		private List<Student> students = new ArrayList<>();

		public StudentRepository() {
				students.add(new Student(1, "Ravi", 21));
				students.add(new Student(2, "Aisha", 20));
				students.add(new Student(3, "Kumar", 22));
		}

		public List<Student> findAll() {
				return students;
		}

        public void save(Student student) {
			students.add(student);
		}

		// add the logic to get the student by id from the List
		
}