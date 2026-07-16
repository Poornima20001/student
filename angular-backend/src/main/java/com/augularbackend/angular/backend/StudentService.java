package com.augularbackend.angular.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepostity studentRepo;

    public StudentEntiry addStudent(StudentEntiry student) {
        return studentRepo.save(student);
    }

    public List<StudentEntiry> getAllStudents() {
        return studentRepo.findAll();
    }

    public StudentEntiry getStudent(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public StudentEntiry updateStudent(Long id, StudentEntiry student) {

        StudentEntiry entity = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        entity.setName(student.getName());
        entity.setEmail(student.getEmail());

        return studentRepo.save(entity);
    }

    public String deleteStudent(Long id) {

        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            return "Student successfully deleted";
        }

        return "Student not found";
    }
}