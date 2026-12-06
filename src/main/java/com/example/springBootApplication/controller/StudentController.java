package com.example.springBootApplication.controller;

import com.example.springBootApplication.dto.StudentDTO;
import com.example.springBootApplication.entity.Student;
import com.example.springBootApplication.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/student")
    public List<Student> getStudent() {
        return studentRepository.findAll();
    }

    @GetMapping("/student/{id}")
    public StudentDTO getStudentById() {
        return new StudentDTO(4L, "Morrish", "Morrishmahato123@gmail.com");
    }
}