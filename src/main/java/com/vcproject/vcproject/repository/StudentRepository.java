package com.vcproject.vcproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcproject.vcproject.pojo.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{
	
}