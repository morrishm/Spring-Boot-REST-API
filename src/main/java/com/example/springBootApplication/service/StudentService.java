package com.example.springBootApplication.service;

import com.example.springBootApplication.dto.StudentDTO;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

    StudentDTO createNewStudent(StudentDTO studentDTO);

    StudentDTO updateStudent(Long id, StudentDTO studentDTO);

    StudentDTO updatePartialStudent(Long id, Map<String, Object> updates);

    void deleteStudentById(Long id);
}