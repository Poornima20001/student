package com.vcproject.vcproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcproject.vcproject.service.Studentcourse;

@RestController
public class ServicecoursseController{
	@Autowired
	private Studentcourse service;
	@PostMapping("/save")
	public String  savedetails(@RequestParam int studentid, @RequestParam int courseid) {
		return service.save(studentid, courseid);
	}
	
	
}