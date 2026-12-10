package com.example.demo.controller;


import com.example.demo.dto.StudentDto;
import com.example.demo.service.impl.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    @GetMapping("/student")
    public ResponseEntity<List<StudentDto>> getStudent(){
        //return new StudentDto(1,"a","adhdbah@gmail.com");
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }
    @GetMapping("/student/{id}")
    public StudentDto getStudent(@PathVariable long id){
        return studentService.getStudentById(id);
    }
    @PostMapping("student")
    public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentDto){
      return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(studentDto));
    }
//    @PutMapping("student/{id}")
//    public ResponseEntity<StudentDto> updateStudent(@RequestBody StudentDto studentDto,@PathVariable long id){
//        return ResponseEntity.ok(studentService.updateStudent(studentDto,id));
//    }
//    @DeleteMapping("student/{id}")
//    public ResponseEntity<void> deleteStudentById(@PathVariable long id){}
//    return ResponseEntity.noContent().build();

}
