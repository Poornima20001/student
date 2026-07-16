package com.augularbackend.angular.backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepostity extends JpaRepository<StudentEntiry,Long> {
}
