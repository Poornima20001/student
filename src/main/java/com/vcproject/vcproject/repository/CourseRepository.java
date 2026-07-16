package com.vcproject.vcproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcproject.vcproject.pojo.Course;
import com.vcproject.vcproject.pojo.Student;

public interface CourseRepository extends JpaRepository<Course,Integer>{

Course findByName(String name);
	
}


