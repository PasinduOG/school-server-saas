package edu.icet.saas.service.impl;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.entity.StudentEntity;
import edu.icet.saas.repository.StudentRepository;
import edu.icet.saas.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public void addStudent(StudentDto studentDto) {
        StudentEntity studentEntity = modelMapper.map(studentDto, StudentEntity.class);
        repository.save(studentEntity);
    }

    @Override
    public void updateStudent(StudentDto studentDto, UUID uuid) {
        StudentEntity studentEntity = modelMapper.map(studentDto, StudentEntity.class);
        studentEntity.setId(uuid);
        repository.save(studentEntity);
    }

    @Override
    public void deleteStudent(UUID uuid) {
        repository.deleteById(uuid);
    }

    @Override
    public StudentDto getStudent(UUID uuid) {
        StudentEntity studentEntity = repository.findById(uuid).get();
        return modelMapper.map(studentEntity, StudentDto.class);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        return repository.findAll().stream()
                .map(studentEntity -> modelMapper.map(studentEntity, StudentDto.class))
                .toList();
    }
}
