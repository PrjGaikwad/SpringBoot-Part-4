package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductRestController {

	@GetMapping("/find/code")
	public String showDataA() {
		return "Hello";

	}

	@GetMapping("/find/{id}")
	public String showDataB(@PathVariable String id) {
		System.out.println("Hello");
		return "Data is " + id;
	}

	@GetMapping("/count/{code}/{name}")
	public String show(@PathVariable String code, @PathVariable String name) {
		return "code " + code + "name" + name;
	}
}
