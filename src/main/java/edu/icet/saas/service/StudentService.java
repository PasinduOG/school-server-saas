package edu.icet.saas.service;

import edu.icet.saas.dto.StudentDto;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    void addStudent(StudentDto studentDto);
    void updateStudent(StudentDto studentDto, UUID uuid);
    void deleteStudent(UUID uuid);
    StudentDto getStudent(UUID uuid);
    List<StudentDto> getAllStudents();
}
