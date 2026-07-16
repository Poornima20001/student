package com.vcproject.vcproject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcproject.vcproject.pojo.Course;
import com.vcproject.vcproject.pojo.Student;
import com.vcproject.vcproject.service.Courseservice;

import jakarta.validation.Valid;

@RestController
public class Coursecontroller {
	@Autowired
	private Courseservice cservice;
	@GetMapping("/coursesave")
	public List<Course>getallcourse(){
		return cservice.getcourse();
		
	}
	@GetMapping("/course")
	public Course getcourse(@RequestParam int id) {
		return cservice.getcourseid(id);
	}
	@GetMapping ("/name")
	public Course getname(@RequestParam String name) {
		return cservice.getname(name);
		
	}
	@GetMapping("/courses")
	public Page<Course>getpage(@RequestParam int pageno,@RequestParam int size){
		Pageable pageable=PageRequest.of(pageno, size);
		
		return cservice.getpagecourse(pageable);
	}

	

}
