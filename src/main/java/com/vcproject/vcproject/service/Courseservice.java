package com.vcproject.vcproject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.vcproject.vcproject.pojo.Course;
import com.vcproject.vcproject.repository.CourseRepository;

@Service
public class Courseservice {
	@Autowired
	private CourseRepository courserepo;
	
	public List<Course>getcourse(){
		return courserepo.findAll();
		
	}
	public Course getcourseid(int id) {
		return courserepo.findById(id).get();
	}
	public Course  getname(String name) {
		return courserepo.findByName(name);
	}
	public Page<Course>getpagecourse(Pageable pageable){
		return courserepo.findAll(pageable);
		
	}
	

}
