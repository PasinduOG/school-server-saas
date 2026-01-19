package edu.icet.saas.service;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.exception.StudentNotFoundException;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface StudentService {
    void add(StudentDto studentDto) throws StudentNotFoundException;

    void update(StudentDto studentDto, UUID uuid) throws StudentNotFoundException;

    void delete(UUID uuid) throws StudentNotFoundException;

    StudentDto getById(UUID uuid) throws StudentNotFoundException;

    Page<@NotNull StudentDto> getAll(Pageable pageable);
}
