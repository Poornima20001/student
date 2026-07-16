package com.vcproject.vcproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcproject.vcproject.pojo.Student;
import com.vcproject.vcproject.repository.StudentRepository;

@Service
public class Studentservice {
@Autowired
 private StudentRepository stdrepo;
//getdetails
public List<Student>  getStudent() {
	return stdrepo.findAll();
//getid
}
	public Student getid(int id) {
     return stdrepo.findById(id).get();
	}
	public Student users(int id){
		return stdrepo.findById(id).get();
		
	}
	
	
	
    public ResponseEntity<String> users1(@RequestParam int id) {
        try {
        	stdrepo.findById(id).orElseThrow(()->{throw new RuntimeException("data not found");

        } );}
        	
    catch (RuntimeException e) {
    	String message =e.getMessage();
            return new ResponseEntity<>(message,HttpStatus.NOT_FOUND);
        }
    return new ResponseEntity<>("founded",HttpStatus.OK);

}
    public Page<Student> getStudentsWithPagination(Pageable pageable) {
        return stdrepo.findAll(pageable);
}
    public void saveStudent(Student student) {
        System.out.println("Saving student: " + student.getName());
    }
}

