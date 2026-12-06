package com.example.springBootApplication.repository;

import com.example.springBootApplication.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository <Student, Long> {


}
