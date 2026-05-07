package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
  @CrossOrigin
public class student_controller {
    @Autowired     
	Repository repo;
     
    @PostMapping("/students")
    Student savestudent(@RequestBody Student student) {
    	return repo.save(student);
    }
    
    @GetMapping("/students")
    List<Student> getStudents(){
    	
    	return repo.findAll();
    }
	
}
