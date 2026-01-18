package edu.icet.saas.service.impl;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.entity.StudentEntity;
import edu.icet.saas.repository.StudentRepository;
import edu.icet.saas.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public void addStudent(StudentDto studentDto) {
        repository.save(modelMapper.map(studentDto, StudentEntity.class));
    }

    @Override
    public boolean updateStudent(StudentDto studentDto, UUID uuid) {
        if(repository.existsById(uuid)) return false;
        studentDto.setId(uuid);
        repository.save(modelMapper.map(studentDto, StudentEntity.class));
        return true;
    }

    @Override
    public boolean deleteStudent(UUID uuid) {
        if(repository.existsById(uuid)) return false;
        repository.deleteById(uuid);
        return true;
    }

    @Override
    public StudentDto getStudent(UUID uuid) {
        return modelMapper.map(repository.findById(uuid), StudentDto.class);
    }

    @Override
    public Page<@NotNull StudentDto> getAllStudents(Pageable pageable) {
        return repository.findAll(pageable)
                .map(studentEntity -> modelMapper.map(studentEntity, StudentDto.class));
    }
}
