package edu.icet.saas.service;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.exception.SchoolNotFoundException;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SchoolService {
    void add(SchoolDto schoolDto);

    void update(SchoolDto schoolDto, int id) throws SchoolNotFoundException;

    void delete(int id) throws SchoolNotFoundException;

    SchoolDto getById(int id) throws SchoolNotFoundException;

    Page<@NotNull SchoolDto> getAll(Pageable pageable);
}
