package edu.icet.saas.service;

import edu.icet.saas.dto.StudentDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface StudentService {
    void addStudent(StudentDto studentDto);

    boolean updateStudent(StudentDto studentDto, UUID uuid);

    boolean deleteStudent(UUID uuid);

    StudentDto getStudent(UUID uuid);

    Page<@NotNull StudentDto> getAllStudents(Pageable pageable);
}
