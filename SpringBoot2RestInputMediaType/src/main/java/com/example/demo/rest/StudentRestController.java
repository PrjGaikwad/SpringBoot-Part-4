package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;

@RestController
public class StudentRestController {

	@PostMapping("/data")
	public String readData(@RequestBody Student student) {
		
		return "Data is :"+ student;
	}
}
