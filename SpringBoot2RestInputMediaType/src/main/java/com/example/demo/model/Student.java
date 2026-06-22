package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class Student {

	private Integer sid;
	private String sname;
	private Double sfee;
	@JsonIgnore
	private String password;
}
