package edu.icet.saas.service.impl;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.entity.SchoolEntity;
import edu.icet.saas.repository.SchoolRepository;
import edu.icet.saas.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {
    private final SchoolRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public void addSchool(SchoolDto schoolDto) {
        repository.save(modelMapper.map(schoolDto, SchoolEntity.class));
    }

    @Override
    public boolean updateSchool(SchoolDto schoolDto, int id) {
        if(repository.existsById(id)) return false;
        schoolDto.setId(id);
        repository.save(modelMapper.map(schoolDto, SchoolEntity.class));
        return true;
    }

    @Override
    public boolean deleteSchool(int id) {
        if(repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    @Override
    public SchoolDto getSchool(int id) {
        return modelMapper.map(repository.findById(id), SchoolDto.class);
    }

    @Override
    public Page<@NotNull SchoolDto> getAllSchools(Pageable pageable) {
        return repository.findAll(pageable)
                .map(schoolEntity -> modelMapper.map(schoolEntity, SchoolDto.class));
    }
}
