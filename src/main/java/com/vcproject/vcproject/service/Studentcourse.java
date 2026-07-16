package com.vcproject.vcproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcproject.vcproject.pojo.Course;
import com.vcproject.vcproject.pojo.Student;
import com.vcproject.vcproject.repository.CourseRepository;
import com.vcproject.vcproject.repository.StudentRepository;

@Service
public class Studentcourse{
	@Autowired
	private StudentRepository studentRepo;
	@Autowired
	private CourseRepository courseRepo;
	public String save(int studentid,int courseid) {
		Student student=studentRepo.findById(studentid).orElseThrow(()->
													new RuntimeException("Student not found"));
		Course course=courseRepo.findById(courseid).orElseThrow(()->
								new RuntimeException("course nor found"));
		List<Course>courses=student.getCourse();
		courses.add(course);
		List<Student>students=course.getStudent();
		students.add(student);
		studentRepo.save(student);
		courseRepo.save(course);
		return "data add sucussfully";
		
		
	}
	
	
	
	
}