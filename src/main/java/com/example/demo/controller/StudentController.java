package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
	//StudentService stuService = new StudentService();
	
	@Autowired
	StudentService stuService;
	
	
	
	
	
	@PostMapping("/drk/cse/stu")
	public String saveStudent(@RequestBody  Student stuData) {
		
		
		stuService.insertInoDB(stuData);
		
		
		return "successsfully saved student";
	}

}
