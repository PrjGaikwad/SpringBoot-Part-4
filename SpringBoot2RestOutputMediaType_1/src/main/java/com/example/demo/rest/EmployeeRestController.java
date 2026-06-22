package com.example.demo.rest;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.model.Model;
import com.example.demo.model.Product;
import com.example.demo.model.Vendor;
@RestController
public class EmployeeRestController {

	@GetMapping("/a")
	public String showA() {
		return "Hello";
	}
	
	@GetMapping("/b")
    public Employee showB() {
    	return new Employee(1, "aaa");
    }
	
	@GetMapping("/c")
	public List<Employee> showC(){
		return Arrays.asList(
				new Employee(10, "aaa"),
				new Employee(12, "bbb"),
				new Employee(13, "ccc")
				);
	}
	
	@GetMapping("/d")
	public Map<String, String> showD(){
		return Map.of("k1","k2","k3","k4");
	}
	
	@GetMapping("/e")
	public Product showE() {
		return new Product(2,2, new Model(2, "aaa", new Vendor(1, "ccc")));
	}
}
