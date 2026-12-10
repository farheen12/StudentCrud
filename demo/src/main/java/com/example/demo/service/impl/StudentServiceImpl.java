package com.example.demo.service.impl;

import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
    private final StudentRepository studentRepository;
    private ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        List<StudentDto> studentsDto=students.
                stream()
                .map(s->new StudentDto(s.getId(),s.getName(),s.getEmail()))
                . toList();
        return studentsDto;
    }

    @Override
    public StudentDto getStudentById(long id) {
        Optional<Student> student=studentRepository.findById(id);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student=modelMapper.map(studentDto,Student.class);
       Student studentNew=studentRepository.save(student);
       return modelMapper.map(studentNew,StudentDto.class);
    }
}
