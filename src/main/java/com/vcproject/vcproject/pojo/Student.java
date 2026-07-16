package com.vcproject.vcproject.pojo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
@Entity
public class Student {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id ;
	@NotNull(message = "Username must not be null")
	@NotBlank(message = "Username must not be blank")
	private String name;
	@ManyToMany(cascade=CascadeType.ALL)
	@JoinTable(name="Studentandcourse",joinColumns=@JoinColumn(name="studid"),
	inverseJoinColumns=@JoinColumn(name="courseid"))
	@JsonBackReference
	
	private List<Course> course;
	public Student() {
		
	}
	public Student(int id, String name, List<Course> course) {
	
		this.id = id;
		this.name = name;
		this.course = course;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Course> getCourse() {
		return course;
	}
	public void setCourse(List<Course> course) {
		this.course = course;
	}
	
	
	
	
}