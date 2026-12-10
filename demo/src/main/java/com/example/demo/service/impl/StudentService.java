package com.example.demo.service.impl;

import com.example.demo.dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {

    List<StudentDto> getAllStudents();
    StudentDto getStudentById(long id);
    StudentDto createStudent(StudentDto studentDto);
}
