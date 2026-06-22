package com.example.demo;

import com.example.demo.model.Student;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Test {

	public static void main1(String[] args) {
		
		try {
			String str = "{\"sid\":12,\"sname\":\"ppp\",\"sfee\":23.3}";
			ObjectMapper obj = new ObjectMapper();
			
			Student std = obj.readValue(str, Student.class);
			System.out.println(std);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		try {
			Student std = new Student();
			std.setSid(12);
			std.setSname("ppp");
			std.setSfee(23.3);
			std.setPassword("wwerw");
			
			ObjectMapper obj = new ObjectMapper();
			String json = obj.writeValueAsString(std);
			System.out.println(json);
		}
		catch(Exception e) { 
			e.printStackTrace();
		}
	}
}
