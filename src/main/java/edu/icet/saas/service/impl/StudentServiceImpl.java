package edu.icet.saas.service.impl;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.exception.StudentNotFoundException;
import edu.icet.saas.mapper.StudentMapper;
import edu.icet.saas.repository.StudentRepository;
import edu.icet.saas.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper studentMapper;

    @Override
    public void add(StudentDto studentDto) {
        repository.save(studentMapper.toEntity(studentDto));
    }

    @Override
    public void update(StudentDto studentDto, UUID uuid) throws StudentNotFoundException {
        if (!repository.existsById(uuid)) throw new StudentNotFoundException("Student not found to update!");
        studentDto.setId(uuid);
        repository.save(studentMapper.toEntity(studentDto));
    }

    @Override
    public void delete(UUID uuid) throws StudentNotFoundException {
        if (!repository.existsById(uuid)) throw new StudentNotFoundException("Student not found to delete!");
        repository.deleteById(uuid);
    }

    @Override
    public StudentDto getById(UUID uuid) throws StudentNotFoundException {
        return studentMapper.toDto(repository.findById(uuid)
                .orElseThrow(() -> new StudentNotFoundException("Student not found")));
    }

    @Override
    public Page<@NotNull StudentDto> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(studentMapper::toDto);
    }
}
