package edu.icet.saas.service.impl;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.exception.SchoolNotFoundException;
import edu.icet.saas.mapper.SchoolMapper;
import edu.icet.saas.repository.SchoolRepository;
import edu.icet.saas.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {
    private final SchoolRepository repository;
    private final SchoolMapper schoolMapper;

    @Override
    public void add(SchoolDto schoolDto) {
        repository.save(schoolMapper.toEntity(schoolDto));
    }

    @Override
    public void update(SchoolDto schoolDto, int id) throws SchoolNotFoundException {
        if (!repository.existsById(id)) throw new SchoolNotFoundException("School not found to update!");
        schoolDto.setId(id);
        repository.save(schoolMapper.toEntity(schoolDto));
    }

    @Override
    public void delete(int id) throws SchoolNotFoundException {
        if (!repository.existsById(id)) throw new SchoolNotFoundException("School not found to delete!");
        repository.deleteById(id);
    }

    @Override
    public SchoolDto getById(int id) throws SchoolNotFoundException {
        return schoolMapper.toDto(repository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException("School not found!")));
    }

    @Override
    public Page<@NotNull SchoolDto> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(schoolMapper::toDto);
    }
}
