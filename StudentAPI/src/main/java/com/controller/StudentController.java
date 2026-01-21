
package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	// update this method to return the object with importing the Student class[model class] as specified in the instruction.
	@GetMapping("/students")
	public String testApi() {
		return "Student API is running";
	}
}