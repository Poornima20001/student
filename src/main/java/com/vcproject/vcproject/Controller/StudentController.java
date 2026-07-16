package com.vcproject.vcproject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcproject.vcproject.pojo.Student;
import com.vcproject.vcproject.service.Studentservice;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	@Autowired
	private Studentservice stdcontroler;
	@GetMapping("/add")
	public List<Student>getallStudent(){
		return stdcontroler.getStudent();
		
	}
	@GetMapping("/get")
	public Student getstudent(@RequestParam int id) {
		return stdcontroler.getid(id);
	}
	@GetMapping("/get1")
	  public ResponseEntity<String> student(@RequestParam int id){
		return stdcontroler.users1(id);
	}
	@GetMapping("/students")
	//student?pageno=0&size=10
	public Page <Student>getGetPage(@RequestParam int pageno,@RequestParam int size ){
		Pageable pageable=PageRequest.of(pageno,size);
		return stdcontroler.getStudentsWithPagination(pageable);
		
		
	}
	@PostMapping("/createmap")
	public ResponseEntity<String>creatuser(@Valid @RequestBody Student student){
	 stdcontroler.saveStudent(student);
	 return ResponseEntity.ok("Student ok");
		
	}

}
